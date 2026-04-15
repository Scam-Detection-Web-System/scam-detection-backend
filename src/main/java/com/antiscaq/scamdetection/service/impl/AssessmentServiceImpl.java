package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.common.dto.PhoneMeta;
import com.antiscaq.scamdetection.common.enums.PhoneType;
import com.antiscaq.scamdetection.common.enums.ReportStatus;
import com.antiscaq.scamdetection.common.exception.AppException;
import com.antiscaq.scamdetection.common.exception.ErrorCode;
import com.antiscaq.scamdetection.domain.Assessment;
import com.antiscaq.scamdetection.domain.User;
import com.antiscaq.scamdetection.dto.request.AssessmentCreationRequest;
import com.antiscaq.scamdetection.dto.request.AssessmentUpdateRequest;
import com.antiscaq.scamdetection.dto.response.AssessmentResponse;
import com.antiscaq.scamdetection.mapper.AssessmentMapper;
import com.antiscaq.scamdetection.repository.AssessmentRepository;
import com.antiscaq.scamdetection.repository.PhoneReportRepository;
import com.antiscaq.scamdetection.service.AssessmentService;
import com.antiscaq.scamdetection.service.PhonePrefixService;
import com.antiscaq.scamdetection.service.UserService;
import com.antiscaq.scamdetection.validation.PhoneValidation;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Transactional
public class AssessmentServiceImpl implements AssessmentService {
    AssessmentMapper assessmentMapper;
    AssessmentRepository assessmentRepository;
    UserService userService;
    PhoneValidation phoneValidation;
    PhonePrefixService phonePrefixService;
    PhoneReportRepository  phoneReportRepository;

    @Override
    public AssessmentResponse createAssessment(AssessmentCreationRequest request) {
        if (assessmentRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new AppException(ErrorCode.ASSESSMENT_PHONE_NUMBER_EXISTED);
        }

        String normalizedPhone = phoneValidation.normalizePhoneNumber(request.getPhoneNumber());
        phoneValidation.validatePhoneNumber(normalizedPhone);
        PhoneType phoneType = phoneValidation.detectType(normalizedPhone);
        PhoneMeta phoneMeta = phonePrefixService.detectPhoneMeta(normalizedPhone, phoneType);

        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserEntityById(userId);

        Assessment assessment = assessmentMapper.toAssessment(request);
        assessment.setUser(user);
        assessment.setPhoneType(phoneType);
        assessment.setCarrier(phoneMeta.getCarrier());
        assessment.setArea(phoneMeta.getArea());

        Assessment savedAssessment = assessmentRepository.save(assessment);
        AssessmentResponse assessmentResponse = assessmentMapper.toAssessmentResponse(savedAssessment);
        getReportStats(assessmentResponse, normalizedPhone);
        return assessmentResponse;
    }

    @Override
    public AssessmentResponse getAssessmentById(String assessmentId) {
        Assessment assessment = assessmentRepository.findById(assessmentId)
                .orElseThrow(() -> new AppException(ErrorCode.ASSESSMENT_NOT_EXISTED));

        AssessmentResponse assessmentResponse = assessmentMapper.toAssessmentResponse(assessment);
        String phoneNumber = assessment.getPhoneNumber();
        getReportStats(assessmentResponse, phoneNumber);
        return assessmentResponse;
    }

    @Override
    public Page<AssessmentResponse> getAllAssessments(int page, int size) {
        Page<Assessment> assessments = assessmentRepository.findAll(
                PageRequest.of(page, size, Sort.by("createdAt").descending()));
        return assessments.map(assessmentMapper::toAssessmentResponse);
    }

    @Override
    public AssessmentResponse getAssessmentByPhoneNumber(String phoneNumber) {
        String normalizedPhone = phoneValidation.normalizePhoneNumber(phoneNumber);
        Assessment assessment = assessmentRepository.findByPhoneNumber(normalizedPhone)
                .orElseThrow(() -> new AppException(ErrorCode.ASSESSMENT_NOT_EXISTED));
        return assessmentMapper.toAssessmentResponse(assessment);
    }

    @Override
    public AssessmentResponse updateAssessment(String assessmentId, AssessmentUpdateRequest request) {
        Assessment assessment = assessmentRepository.findById(assessmentId)
                .orElseThrow(() -> new AppException(ErrorCode.ASSESSMENT_NOT_EXISTED));
        assessmentMapper.updateAssessment(assessment, request);
        return assessmentMapper.toAssessmentResponse(assessmentRepository.save(assessment));
    }

    private void getReportStats(AssessmentResponse response, String phone) {
        long total = phoneReportRepository.countByPhoneNumber(phone);
        long valid = phoneReportRepository.countByPhoneNumberAndStatus(phone, ReportStatus.VALID);
        response.setTotalReports(total);
        response.setValidReports(valid);
    }
}
