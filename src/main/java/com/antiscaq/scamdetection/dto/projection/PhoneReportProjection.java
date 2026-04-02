package com.antiscaq.scamdetection.dto.projection;

import java.time.LocalDateTime;

public interface PhoneReportProjection {
    String getPhoneNumber();
    Long getTotalReports();
    LocalDateTime getFirstCreatedAt();
}
