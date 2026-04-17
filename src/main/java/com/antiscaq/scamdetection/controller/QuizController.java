package com.antiscaq.scamdetection.controller;

import com.antiscaq.scamdetection.common.response.ApiResponse;
import com.antiscaq.scamdetection.dto.request.QuizSubmitRequest;
import com.antiscaq.scamdetection.dto.request.QuizTopicCreationRequest;
import com.antiscaq.scamdetection.dto.response.QuizAttemptResponse;
import com.antiscaq.scamdetection.dto.response.QuizSubmitResponse;
import com.antiscaq.scamdetection.dto.response.QuizTopicResponse;
import com.antiscaq.scamdetection.service.QuizService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/quiz")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Tag(name = "Quiz API", description = "Quản lí quiz")
public class QuizController {
    QuizService quizService;

    @PostMapping("/submit")
    @Operation(description = "Submit quiz (User)")
    public ResponseEntity<ApiResponse<QuizSubmitResponse>> submitQuiz(@RequestBody QuizSubmitRequest request) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Quiz submitted successfully", quizService.submitQuiz(request)));
    }

    @GetMapping("/history")
    @Operation(description = "History quiz (user)")
    public ResponseEntity<ApiResponse<List<QuizAttemptResponse>>> getQuizHistory() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(quizService.getQuizHistory()));
    }
}
