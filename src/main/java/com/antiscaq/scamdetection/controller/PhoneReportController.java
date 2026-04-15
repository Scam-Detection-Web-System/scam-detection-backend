package com.antiscaq.scamdetection.controller;

import com.antiscaq.scamdetection.common.enums.ReportStatus;
import com.antiscaq.scamdetection.common.response.ApiResponse;
import com.antiscaq.scamdetection.dto.request.PhoneReportRequest;
import com.antiscaq.scamdetection.dto.request.ReportUpdateStatusRequest;
import com.antiscaq.scamdetection.dto.response.*;
import com.antiscaq.scamdetection.service.PhoneReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reports")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Tag(name = "Phone Report API", description = "Quản lí report")
public class PhoneReportController {
    PhoneReportService phoneReportService;

    @PostMapping()
    @Operation(description = "Tạo mới Report")
    public ResponseEntity<ApiResponse<PhoneReportResponse>> createPhoneReport(@RequestBody @Valid PhoneReportRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Report created successfully", phoneReportService.createPhoneReport(request)));
    }

    @GetMapping("/groups")
    @Operation(description = "Lấy danh sách report group theo sdt và filter theo status")
    public ResponseEntity<ApiResponse<Page<PhoneReportGroupResponse>>> getReportGroups(
            @RequestParam(required = false) ReportStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(phoneReportService.getReportGroups(status, pageable)));
    }

    @GetMapping("/groups/hot")
    @Operation(description = "Lấy các report group theo sdt filter theo status valid có count > 5 (dành cho Manager đọc để viết đánh giá")
    public ResponseEntity<ApiResponse<Page<PhoneReportGroupResponse>>> getHotReports(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(phoneReportService.getHotValidReports(pageable)));
    }

    @PutMapping("/status/{reportId}")
    @Operation(description = "Update status report theo report id")
    public ResponseEntity<ApiResponse<PhoneReportResponse>> updateStatusReport(@PathVariable String reportId, @RequestBody ReportUpdateStatusRequest request){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Report updated successfully",phoneReportService.updateReportStatus(reportId, request)));
    }

    @GetMapping("/{reportId}")
    @Operation(description = "Lấy report theo report id")
    public ResponseEntity<ApiResponse<PhoneReportResponse>> getReportById(@PathVariable String reportId){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(phoneReportService.getReportById(reportId)));
    }

    @GetMapping("/status")
    @Operation(description = "Lấy report theo status (group phone number)")
    public ResponseEntity<ApiResponse<List<PhoneReportFilterResponse>>>getReportByStatus (@RequestParam ReportStatus status){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(phoneReportService.getReportsByStatus(status)));
    }

    @GetMapping("/my-reports")
    @Operation(description = "Show các report (trạng thái) cho user xem ở user profile")
    public ResponseEntity<ApiResponse<List<UserReportResponse>>> getMyReports(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(phoneReportService.getUserReports()));
    }

    @GetMapping("/top")
    @Operation(description = "Lấy top 15 phone number bị report nhiều nhất")
    public ResponseEntity<ApiResponse<List<TopReportedPhoneResponse>>>getTopPhoneReports (){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(phoneReportService.getTopPhoneReports()));
    }
}
