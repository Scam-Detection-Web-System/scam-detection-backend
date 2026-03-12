package com.antiscaq.scamdetection.dto.request;

import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PasswordUpdateRequest {
    @Size(min = 8, message = "Password must be at least 8 characters")
    String oldPassword;

    @Size(min = 8, message = "Password must be at least 8 characters")
    String newPassword;
}
