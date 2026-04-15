package com.antiscaq.scamdetection.dto.request;

import com.antiscaq.scamdetection.common.enums.PhoneType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AssessmentUpdateRequest {
    String phoneNumber;
    PhoneType phoneType;
    String carrier;
    String area;
    String label;
    String riskLevel;
    String review;
    List<String> actions;
    List<String> advices;
}
