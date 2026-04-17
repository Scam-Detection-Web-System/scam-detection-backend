package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.dto.request.QuestionCreationRequest;
import com.antiscaq.scamdetection.dto.request.QuestionUpdateRequest;
import com.antiscaq.scamdetection.dto.response.QuestionResponse;

import java.util.List;


public interface QuestionService {
    List<QuestionResponse> createQuestion(String topicId, List<QuestionCreationRequest> requests);
    QuestionResponse updateQuestion(String questionId, QuestionUpdateRequest request);

}
