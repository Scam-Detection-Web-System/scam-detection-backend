package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.dto.response.OverviewStatsResponse;
import com.antiscaq.scamdetection.dto.response.TopReportedPhoneResponse;
import com.antiscaq.scamdetection.repository.AssessmentRepository;
import com.antiscaq.scamdetection.repository.PhoneReportRepository;
import com.antiscaq.scamdetection.repository.UserRepository;
import com.antiscaq.scamdetection.service.DashboardService;
import com.antiscaq.scamdetection.service.PhoneReportService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class DashboardServiceImpl implements DashboardService {
    PhoneReportRepository phoneReportRepository;
    UserRepository userRepository;
    AssessmentRepository assessmentRepository;
    PhoneReportService phoneReportService;

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public OverviewStatsResponse getOverviewStats() {
        LocalDateTime startDay = LocalDate.now().atStartOfDay();
        return OverviewStatsResponse.builder()
                .totalReports(phoneReportRepository.count())
                .reportsToday(phoneReportRepository.countByCreatedAtAfter(startDay))
                .totalAssessments(assessmentRepository.count())
                .totalUsers(userRepository.count())
                .build();
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public List<TopReportedPhoneResponse> getTopPhoneReports() {
        return phoneReportService.getTopPhoneReports();
    }
}
