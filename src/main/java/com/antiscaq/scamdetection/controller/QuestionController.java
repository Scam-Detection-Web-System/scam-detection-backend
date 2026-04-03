package com.antiscaq.scamdetection.controller;

import com.antiscaq.scamdetection.common.response.ApiResponse;
import com.antiscaq.scamdetection.dto.request.QuestionCreationRequest;
import com.antiscaq.scamdetection.dto.request.QuestionUpdateRequest;
import com.antiscaq.scamdetection.dto.response.QuestionResponse;
import com.antiscaq.scamdetection.service.QuestionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/questions")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Tag(name = "Question API", description = "Quản lí question")
public class QuestionController {
    QuestionService questionService;

    @PostMapping("/topic/{topicId}")
    @Operation(description = "Tạo mới Topic")
    public ResponseEntity<ApiResponse<QuestionResponse>> createQuestion(@PathVariable String topicId,
                                                                        @RequestBody QuestionCreationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Question created successfully", questionService.createQuestion(topicId, request)));
    }

    @PutMapping("/{questionId}")
    @Operation(description = "Update question theo id")
    public ResponseEntity<ApiResponse<QuestionResponse>> updateQuestion(@PathVariable String questionId, @RequestBody QuestionUpdateRequest request){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Question updated successfully", questionService.updateQuestion(questionId, request)));
    }
}
