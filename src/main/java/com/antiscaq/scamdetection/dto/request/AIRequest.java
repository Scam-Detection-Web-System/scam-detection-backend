package com.antiscaq.scamdetection.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AIRequest {
    String platform;
    String chatId;
    String text;
    List<String> imageUrls;
}
