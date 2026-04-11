package com.antiscaq.scamdetection.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PhoneReportResponse {
    String reportId;
    String userId;
    String phoneNumber;
    String phoneType;
    String carrier;
    String area;
    String label;
    String contactMethod;
    String scamTechnique;
    String content;
    String status;
    LocalDateTime createdAt;
    PredictionResultResponse predictionResult;
}
