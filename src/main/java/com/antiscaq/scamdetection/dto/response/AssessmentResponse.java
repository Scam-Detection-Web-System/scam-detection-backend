package com.antiscaq.scamdetection.dto.response;

import com.antiscaq.scamdetection.common.enums.PhoneType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AssessmentResponse {
    String assessmentId;
    String userId;
    String phoneNumber;
    PhoneType phoneType;
    String carrier;
    String area;
    long totalReports;
    long validReports;
    String label;
    String riskLevel;
    String review;
    List<String> actions;
    List<String> advices;
    List<CommentResponse> comments;
}
