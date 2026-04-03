package com.antiscaq.scamdetection.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class QuestionCreationRequest {
    String content;
    String optionA;
    String optionB;
    String optionC;
    String optionD;
    String correctAnswer;
}
