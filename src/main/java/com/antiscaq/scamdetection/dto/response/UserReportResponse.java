package com.antiscaq.scamdetection.dto.response;

import com.antiscaq.scamdetection.common.enums.ReportStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserReportResponse {
    String reportId;
    String phoneNumber;
    ReportStatus status;
    String message;
    LocalDateTime createdAt;
}
