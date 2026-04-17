package com.antiscaq.scamdetection.controller;

import com.antiscaq.scamdetection.common.response.ApiResponse;
import com.antiscaq.scamdetection.dto.request.AssessmentCreationRequest;
import com.antiscaq.scamdetection.dto.request.AssessmentUpdateRequest;
import com.antiscaq.scamdetection.dto.request.CommentCreationRequest;
import com.antiscaq.scamdetection.dto.request.QuestionUpdateRequest;
import com.antiscaq.scamdetection.dto.response.AssessmentResponse;
import com.antiscaq.scamdetection.dto.response.CommentResponse;
import com.antiscaq.scamdetection.dto.response.QuestionResponse;
import com.antiscaq.scamdetection.service.AssessmentService;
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
@RequestMapping("/api/assessments")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Tag(name = "Assessment API", description = "Quản lí assessment (bài đánh giá sdt lừa đảo")
public class AssessmentController {
    AssessmentService assessmentService;

    @PostMapping()
    @Operation(description = "Tạo bài đánh giá")
    public ResponseEntity<ApiResponse<AssessmentResponse>> createAssessment(@RequestBody AssessmentCreationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Assessment created successfully", assessmentService.createAssessment(request)));
    }

    @GetMapping("/page")
    @Operation(description = "Lấy các assessment (phân trang)")
    public ResponseEntity<ApiResponse<Page<AssessmentResponse>>> getAllAssessments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size ){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(assessmentService.getAllAssessments(page, size)));
    }

    @GetMapping("/{assessmentId}")
    @Operation(description = "Lấy assessment theo id")
    public ResponseEntity<ApiResponse<AssessmentResponse>> getAssessmentById(@PathVariable String assessmentId){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(assessmentService.getAssessmentById(assessmentId)));
    }


    @GetMapping("/phone-number")
    @Operation(description = "Lấy assessment theo sdt (làm search sdt rồi trả assessment")
    public ResponseEntity<ApiResponse<AssessmentResponse>> getAssessmentByPhoneNumber(@RequestParam String phoneNumber){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(assessmentService.getAssessmentByPhoneNumber(phoneNumber)));
    }

    @PutMapping("/{assessmentId}")
    @Operation(description = "Update assessmennt theo id")
    public ResponseEntity<ApiResponse<AssessmentResponse>> updateAssessment(@PathVariable String assessmentId,
                                                                            @RequestBody AssessmentUpdateRequest request){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Assessment updated successfully", assessmentService.updateAssessment(assessmentId, request)));
    }


}
