package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.dto.request.QuestionCreationRequest;
import com.antiscaq.scamdetection.dto.request.QuestionUpdateRequest;
import com.antiscaq.scamdetection.dto.response.QuestionResponse;


public interface QuestionService {
    QuestionResponse createQuestion(String topicId, QuestionCreationRequest request);
    QuestionResponse updateQuestion(String questionId, QuestionUpdateRequest request);

}
