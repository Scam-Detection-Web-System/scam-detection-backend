package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.dto.request.QuizSubmitRequest;
import com.antiscaq.scamdetection.dto.response.QuizAttemptResponse;
import com.antiscaq.scamdetection.dto.response.QuizSubmitResponse;

import java.util.List;

public interface QuizService {
    QuizSubmitResponse submitQuiz(QuizSubmitRequest request);
    List<QuizAttemptResponse> getQuizHistory();
}
