package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.common.enums.ReportStatus;
import com.antiscaq.scamdetection.dto.request.PhoneReportRequest;
import com.antiscaq.scamdetection.dto.request.ReportUpdateStatusRequest;
import com.antiscaq.scamdetection.dto.response.PhoneReportGroupResponse;
import com.antiscaq.scamdetection.dto.response.PhoneReportResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PhoneReportService {
    PhoneReportResponse createPhoneReport(PhoneReportRequest request);
    PhoneReportResponse updateReportStatus(String reportId, ReportUpdateStatusRequest request);
    Page<PhoneReportGroupResponse> getReportGroups(ReportStatus status, Pageable pageable);
    PhoneReportResponse getReportById(String reportId);
    Page<PhoneReportGroupResponse> getHotValidReports(Pageable pageable);
}
