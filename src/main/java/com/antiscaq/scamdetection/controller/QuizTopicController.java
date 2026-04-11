package com.antiscaq.scamdetection.controller;

import com.antiscaq.scamdetection.common.response.ApiResponse;
import com.antiscaq.scamdetection.dto.request.QuizTopicCreationRequest;
import com.antiscaq.scamdetection.dto.request.QuizTopicUpdateRequest;
import com.antiscaq.scamdetection.dto.response.QuizDetailResponse;
import com.antiscaq.scamdetection.dto.response.QuizTopicResponse;
import com.antiscaq.scamdetection.service.QuizTopicService;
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
@RequestMapping("/api/quiz-topics")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Tag(name = "Quiz Topic API", description = "Quản lí chủ đề quiz")
public class QuizTopicController {
    QuizTopicService quizTopicService;

    @PostMapping()
    @Operation(description = "Tạo mới Topic")
    public ResponseEntity<ApiResponse<QuizTopicResponse>> createQuizTopic(@RequestBody QuizTopicCreationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Quiz topic created successfully", quizTopicService.createQuizTopic(request)));
    }

    @GetMapping
    @Operation(description = "Lấy danh sách các quiz topic (admin)")
    public ResponseEntity<ApiResponse<List<QuizTopicResponse>>> getAllQuizTopics(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(quizTopicService.getAllQuizTopics()));
    }

    @PutMapping("/{topicId}")
    @Operation(description = "Update quiz topic id")
    public ResponseEntity<ApiResponse<QuizTopicResponse>> updateUser(@PathVariable String topicId, @RequestBody QuizTopicUpdateRequest request){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Quiz topic updated successfully", quizTopicService.updateQuizTopic(topicId, request)));
    }

    @GetMapping("/{topicId}")
    @Operation(description = "Lấy topic có các câu hỏi bên trong")
    public ResponseEntity<ApiResponse<QuizDetailResponse>> getTopicDetails(@PathVariable String topicId){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(quizTopicService.getTopicDetail(topicId)));
    }
}
