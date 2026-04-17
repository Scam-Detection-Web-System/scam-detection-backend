package com.antiscaq.scamdetection.controller;

import com.antiscaq.scamdetection.common.response.ApiResponse;
import com.antiscaq.scamdetection.dto.request.CommentCreationRequest;
import com.antiscaq.scamdetection.dto.response.CommentResponse;
import com.antiscaq.scamdetection.service.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/comments")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Tag(name = "Comment API", description = "Quản lí comment cho assessment (bài đánh giá)")
public class CommentController {
    CommentService commentService;

    @PostMapping("/assessment/{assessmentId}")
    @Operation(description = "Tạo comment")
    public ResponseEntity<ApiResponse<CommentResponse>> createPhoneReport(@PathVariable String assessmentId,
                                                                          @RequestBody CommentCreationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Comment created successfully", commentService.createComment(request, assessmentId)));
    }

    @GetMapping("/assessment/{assessmentId}")
    @Operation(description = "Lấy các comment theo assessment id (phân trang)")
    public ResponseEntity<ApiResponse<Page<CommentResponse>>> getCommentsByAssessmentId(
            @PathVariable String assessmentId, @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size ){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(commentService.getCommentsByAssessmentId(assessmentId, page, size)));
    }


}
