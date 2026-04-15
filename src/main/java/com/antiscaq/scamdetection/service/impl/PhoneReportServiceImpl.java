package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.common.dto.PhoneMeta;
import com.antiscaq.scamdetection.common.enums.PhoneType;
import com.antiscaq.scamdetection.common.enums.ReportStatus;
import com.antiscaq.scamdetection.common.exception.AppException;
import com.antiscaq.scamdetection.common.exception.ErrorCode;
import com.antiscaq.scamdetection.domain.PhoneReport;
import com.antiscaq.scamdetection.domain.PredictionResult;
import com.antiscaq.scamdetection.domain.User;
import com.antiscaq.scamdetection.dto.request.PhoneReportRequest;
import com.antiscaq.scamdetection.dto.request.ReportUpdateStatusRequest;
import com.antiscaq.scamdetection.dto.response.*;
import com.antiscaq.scamdetection.mapper.PhoneReportMapper;
import com.antiscaq.scamdetection.repository.PhoneReportRepository;
import com.antiscaq.scamdetection.service.PhonePrefixService;
import com.antiscaq.scamdetection.service.PhoneReportService;
import com.antiscaq.scamdetection.service.PredictionService;
import com.antiscaq.scamdetection.service.UserService;
import com.antiscaq.scamdetection.validation.PhoneValidation;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PhoneReportServiceImpl implements PhoneReportService {
    UserService userService;
    PhoneReportRepository reportRepository;
    PhoneReportMapper reportMapper;
    PhoneValidation phoneValidation;
    PhonePrefixService phonePrefixService;
    PredictionService predictionService;

    private void checkDuplicateReport(String userId, String phone) {
        if (reportRepository.existsByUser_UserIdAndPhoneNumber(userId, phone)) {
            throw new AppException(ErrorCode.DUPLICATE_REPORT);
        }
    }

    private void checkDailyLimit(String userId) {
        LocalDateTime start = LocalDate.now().atStartOfDay();
        LocalDateTime end = LocalDate.now().atTime(23, 59, 59);
        long count = reportRepository.countByUser_UserIdAndCreatedAtBetween(userId, start, end);

        if (count >= 4) {
            throw new AppException(ErrorCode.DAILY_LIMIT_EXCEEDED);
        }
    }

    @Override
    public PhoneReportResponse createPhoneReport(PhoneReportRequest request) {
        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserEntityById(userId);

        String normalizedPhone = phoneValidation.normalizePhoneNumber(request.getPhoneNumber());
        phoneValidation.validatePhoneNumber(normalizedPhone);
        PhoneType phoneType = phoneValidation.detectType(normalizedPhone);
        PhoneMeta phoneMeta = phonePrefixService.detectPhoneMeta(normalizedPhone, phoneType);

        checkDuplicateReport(userId, normalizedPhone);
        checkDailyLimit(userId);
        PredictionResultResponse checkResult = predictionService.predict(request.getContent());

        PredictionResult predictionResult = new PredictionResult();
        predictionResult.setToxic(checkResult.isToxic());
        predictionResult.setScore(checkResult.getScore());
        predictionResult.setReason(checkResult.getReason());
        predictionResult.setWords(checkResult.getWords());

        PhoneReport report = reportMapper.toPhoneReport(request);
        report.setUser(user);
        report.setPhoneNumber(normalizedPhone);
        report.setPhoneType(phoneType);
        report.setCarrier(phoneMeta.getCarrier());
        report.setArea(phoneMeta.getArea());
        report.setStatus(ReportStatus.PENDING);
        report.setPredictionResult(predictionResult);
        predictionResult.setPhoneReport(report);
        return reportMapper.toPhoneReportResponse(reportRepository.save(report));
    }

    @Override
    @PreAuthorize("hasAnyRole('MODERATOR','MANAGER')")
    public PhoneReportResponse updateReportStatus(String reportId, ReportUpdateStatusRequest request) {
        PhoneReport report = reportRepository.findById(reportId)
                .orElseThrow(()-> new AppException(ErrorCode.PHONE_REPORT_NOT_EXISTED));

        ReportStatus newStatus = request.getReportStatus();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isModerator = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_MODERATOR"));

        if (isModerator) {
            if (newStatus == ReportStatus.RESOLVED) {
                throw new AppException(ErrorCode.FORBIDDEN);
            }
        }

        report.setStatus(newStatus);
        return reportMapper.toPhoneReportResponse(reportRepository.save(report));
    }

    @Override
    @PreAuthorize("hasRole('MODERATOR')")
    public Page<PhoneReportGroupResponse> getReportGroups(ReportStatus status, Pageable pageable) {
        return reportRepository.getReportGroups(status, pageable);
    }

    @Override
    @PreAuthorize("hasRole('MANAGER')")
    public Page<PhoneReportGroupResponse> getHotValidReports(Pageable pageable) {
        return reportRepository.getHotValidReports(pageable);
    }

    @Override
    public PhoneReportResponse getReportById(String reportId) {
        PhoneReport report = reportRepository.findById(reportId)
                .orElseThrow(()-> new AppException(ErrorCode.PHONE_REPORT_NOT_EXISTED));
        return reportMapper.toPhoneReportResponse(report);
    }

    @Override
    public List<PhoneReportFilterResponse> getReportsByStatus(ReportStatus status) {
        List<PhoneReport> reports = reportRepository.findByStatus(status);

        List<PhoneReportResponse> responseList = reports.stream()
                .map(reportMapper::toPhoneReportResponse)
                .toList();

        Map<String, List<PhoneReportResponse>> grouped = responseList.stream()
                        .collect(Collectors.groupingBy(PhoneReportResponse::getPhoneNumber));

        List<PhoneReportFilterResponse> result = new ArrayList<>();

        for (Map.Entry<String, List<PhoneReportResponse>> entry : grouped.entrySet()) {
            List<PhoneReportResponse> phoneReports = entry.getValue();
            PhoneReportResponse first = phoneReports.get(0);

            PhoneReportFilterResponse res = new PhoneReportFilterResponse();
            res.setPhoneNumber(entry.getKey());
            res.setPhoneType(first.getPhoneType());
            res.setCarrier(first.getCarrier());
            res.setArea(first.getArea());
            res.setTotalReports(String.valueOf(phoneReports.size()));
            res.setPhoneReports(phoneReports);
            result.add(res);
        }

        return result;
    }

    @Override
    public List<UserReportResponse> getUserReports() {
        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        List<PhoneReport> reports = reportRepository.findByUser_UserId(userId);

        return reports.stream().map(report -> {
            UserReportResponse response = new UserReportResponse();
            response.setReportId(report.getReportId());
            response.setPhoneNumber(report.getPhoneNumber());
            response.setStatus(report.getStatus());
            response.setCreatedAt(report.getCreatedAt());

            switch (report.getStatus()) {
                case ReportStatus.PENDING->
                        response.setMessage("Báo cáo của bạn đang chờ duyệt");

                case ReportStatus.VALID ->
                        response.setMessage("Báo cáo của bạn đã được duyệt");

                case ReportStatus.INVALID ->
                        response.setMessage("Báo cáo của bạn đã bị từ chối do nội dung chưa phù hợp. Vui lòng sử dụng ngôn từ chuẩn mực và cung cấp thông tin chính xác khi gửi lại.");

                default ->
                        response.setMessage("Không xác định");
            }
            return response;
        }).toList();
    }

    @Override
    public List<TopReportedPhoneResponse> getTopPhoneReports() {
        return reportRepository.getTopReportedPhones(PageRequest.of(0, 15));
    }
}
