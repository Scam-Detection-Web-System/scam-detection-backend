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
import com.antiscaq.scamdetection.dto.response.PhoneReportGroupResponse;
import com.antiscaq.scamdetection.dto.response.PhoneReportResponse;
import com.antiscaq.scamdetection.dto.response.PredictionResultResponse;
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
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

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
}
