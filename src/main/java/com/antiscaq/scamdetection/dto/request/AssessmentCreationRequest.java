package com.antiscaq.scamdetection.dto.request;

import com.antiscaq.scamdetection.common.enums.PhoneType;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AssessmentCreationRequest {
    String phoneNumber;
    PhoneType phoneType;
    String carrier;
    String area;
    String label;
    String riskLevel;
    String review;
}
