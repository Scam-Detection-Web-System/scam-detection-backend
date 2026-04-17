package com.antiscaq.scamdetection.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class QuizAttemptResponse {
    String attemptId;
    String topicName;
    double score;
    int totalQuestions;
    int correctAnswers;
    LocalDateTime submittedAt;
}
