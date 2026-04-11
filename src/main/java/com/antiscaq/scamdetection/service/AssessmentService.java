package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.dto.request.AssessmentCreationRequest;
import com.antiscaq.scamdetection.dto.request.AssessmentUpdateRequest;
import com.antiscaq.scamdetection.dto.response.AssessmentResponse;
import org.springframework.data.domain.Page;

public interface AssessmentService {
    AssessmentResponse createAssessment(AssessmentCreationRequest request);
    AssessmentResponse getAssessmentById(String assessmentId);
    Page<AssessmentResponse> getAllAssessments(int page, int size);
    AssessmentResponse updateAssessment(String assessmentId, AssessmentUpdateRequest request);
    AssessmentResponse getAssessmentByPhoneNumber(String phoneNumber);
}
