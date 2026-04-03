package com.antiscaq.scamdetection.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class QuestionResultResponse {
     String questionId;
     String content;
     String optionA;
     String optionB;
     String optionC;
     String optionD;
     String correctAnswer;
     String selectedAnswer;
     boolean isCorrect;
}
