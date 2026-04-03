package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.dto.request.QuizSubmitRequest;
import com.antiscaq.scamdetection.dto.response.QuizSubmitResponse;

public interface QuizService {
    QuizSubmitResponse submitQuiz(QuizSubmitRequest request);
}
