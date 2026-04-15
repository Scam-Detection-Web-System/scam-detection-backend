package com.antiscaq.scamdetection.controller;

import com.antiscaq.scamdetection.common.response.ApiResponse;
import com.antiscaq.scamdetection.dto.response.OverviewStatsResponse;
import com.antiscaq.scamdetection.dto.response.TopReportedPhoneResponse;
import com.antiscaq.scamdetection.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/dashboards")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Tag(name = "Dashboard API", description = "Thống kê dashboard Admin")
public class DashboardController {
    DashboardService dashboardService;

    @GetMapping("/overview/stats")
    @Operation(description = "Thống kê chung, dành cho mấy thẻ hiển thị số liệu")
    public ResponseEntity<ApiResponse<OverviewStatsResponse>> getOverviewStats(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(dashboardService.getOverviewStats()));
    }

    @GetMapping("/top/stats")
    @Operation(description = "Xem các số đt bị report nhiều nhất")
    public ResponseEntity<ApiResponse<List<TopReportedPhoneResponse>>> getTopPhoneReports(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(dashboardService.getTopPhoneReports()));
    }
}
