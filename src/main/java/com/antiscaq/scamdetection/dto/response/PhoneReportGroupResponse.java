package com.antiscaq.scamdetection.dto.response;

import com.antiscaq.scamdetection.common.enums.PhoneType;
import lombok.*;
import lombok.experimental.FieldDefaults;


@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PhoneReportGroupResponse {
    String phoneNumber;
    PhoneType phoneType;
    String carrier;
    String area;
    long totalReports;

}
