package com.antiscaq.scamdetection.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class QuizSubmitResponse {
    String topicName;
    double score;
    Integer totalQuestions;
    Integer correctAnswers;
    String message;
    List<QuestionResultResponse> results;
}
