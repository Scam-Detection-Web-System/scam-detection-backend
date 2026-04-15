package com.antiscaq.scamdetection.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TopReportedPhoneResponse {
    String phoneNumber;
    long totalReports;
    LocalDateTime lastReported;
}
