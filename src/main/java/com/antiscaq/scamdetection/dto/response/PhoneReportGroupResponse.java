package com.antiscaq.scamdetection.dto.response;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PhoneReportGroupResponse {
    String phoneNumber;
    Long totalReports;
    boolean hot;
    LocalDateTime firstReportedAt;

    public PhoneReportGroupResponse(String phoneNumber, Long totalReports) {
        this.phoneNumber = phoneNumber;
        this.totalReports = totalReports;
    }

}
