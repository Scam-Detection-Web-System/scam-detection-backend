package com.antiscaq.scamdetection.dto.request;

import com.antiscaq.scamdetection.common.enums.ReportStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ReportUpdateStatusRequest {
    ReportStatus reportStatus;
}
