package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.dto.request.CommentCreationRequest;
import com.antiscaq.scamdetection.dto.response.CommentResponse;
import org.springframework.data.domain.Page;


public interface CommentService {
    CommentResponse createComment(CommentCreationRequest request, String assessmentId);
    Page<CommentResponse> getCommentsByAssessmentId(String assessmentId, int page, int size);

}
