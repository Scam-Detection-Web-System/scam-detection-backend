package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.dto.response.OverviewStatsResponse;
import com.antiscaq.scamdetection.dto.response.TopReportedPhoneResponse;

import java.util.List;

public interface DashboardService {
    OverviewStatsResponse getOverviewStats();
    List<TopReportedPhoneResponse> getTopPhoneReports();
}
