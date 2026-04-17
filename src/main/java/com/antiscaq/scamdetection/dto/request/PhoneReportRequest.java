package com.antiscaq.scamdetection.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PhoneReportRequest {
    @NotBlank(message = "PHONE_NUMBER_REQUIRED")
    String phoneNumber;
    String label;
    String contactMethod;
    String scamTechnique;

    @NotBlank(message = "CONTENT_REQUIRED")
    @Size(max = 500, message = "CONTENT_SIZE")
    String content;
}
