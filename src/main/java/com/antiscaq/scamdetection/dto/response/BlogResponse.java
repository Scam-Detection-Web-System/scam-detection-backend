package com.antiscaq.scamdetection.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BlogResponse {
    String userId;
    String blogId;
    String title;
    String label;
    String snippet;
    String content;
    String imageUrl;
    LocalDateTime createdAt;
}
