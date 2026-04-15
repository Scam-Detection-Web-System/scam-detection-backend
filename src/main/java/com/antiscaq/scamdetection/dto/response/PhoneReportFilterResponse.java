package com.antiscaq.scamdetection.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PhoneReportFilterResponse {
    String phoneNumber;
    String phoneType;
    String carrier;
    String area;
    String totalReports;
    List<PhoneReportResponse> phoneReports;
}
