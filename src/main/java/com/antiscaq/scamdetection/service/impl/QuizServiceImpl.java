package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.domain.*;
import com.antiscaq.scamdetection.dto.request.QuizAnswerRequest;
import com.antiscaq.scamdetection.dto.request.QuizSubmitRequest;
import com.antiscaq.scamdetection.dto.response.QuestionResultResponse;
import com.antiscaq.scamdetection.dto.response.QuizSubmitResponse;
import com.antiscaq.scamdetection.repository.QuestionRepository;
import com.antiscaq.scamdetection.repository.QuizAttemptRepository;
import com.antiscaq.scamdetection.service.QuizService;
import com.antiscaq.scamdetection.service.QuizTopicService;
import com.antiscaq.scamdetection.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class QuizServiceImpl implements QuizService {
    UserService userService;
    QuizTopicService quizTopicService;
    QuestionRepository questionRepository;
    QuizAttemptRepository  quizAttemptRepository;

    private String buildMessage(double score) {
        if (score >= 9) return "Xuất sắc! Bạn rất khó bị lừa!";
        if (score >= 7) return "Tốt! Nhưng vẫn cần cảnh giác!";
        if (score >= 5) return "Trung bình! Dễ bị lừa nếu không chú ý!";
        return "Nguy hiểm! Bạn cần học thêm về các chiêu trò lừa đảo!";
    }

    private QuizSubmitResponse buildResponse(QuizTopic topic, List<Question> questions, Map<String, String> answerMap,
            int correctCount, double score) {

        List<QuestionResultResponse> results = questions.stream()
                .map(q -> {
                    String selected = answerMap.get(q.getQuestionId());
                    boolean isCorrect = selected != null && selected.equals(q.getCorrectAnswer());
                    return QuestionResultResponse.builder()
                            .questionId(q.getQuestionId())
                            .content(q.getContent())
                            .optionA(q.getOptionA())
                            .optionB(q.getOptionB())
                            .optionC(q.getOptionC())
                            .optionD(q.getOptionD())
                            .correctAnswer(q.getCorrectAnswer())
                            .selectedAnswer(selected)
                            .isCorrect(isCorrect)
                            .build();
                }).toList();

        return QuizSubmitResponse.builder()
                .topicName(topic.getTopicName())
                .totalQuestions(questions.size())
                .correctAnswers(correctCount)
                .score(score)
                .message(buildMessage(score))
                .results(results)
                .build();
    }

    @Override
    public QuizSubmitResponse submitQuiz(QuizSubmitRequest request) {
        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserEntityById(userId);

        QuizTopic quizTopic = quizTopicService.getQuizTopic(request.getTopicId());
        List<Question> questions = questionRepository.findByTopicId(request.getTopicId());

        Map<String, String> answerMap = request.getAnswers()
                .stream()
                .collect(Collectors.toMap(QuizAnswerRequest::getQuestionId, QuizAnswerRequest::getSelectedAnswer));

        int correctCount = 0;
        QuizAttempt attempt = new QuizAttempt();
        attempt.setUser(user);
        attempt.setQuizTopic(quizTopic);
        attempt.setTotalQuestions(questions.size());

        List<QuizAnswer> answers = new ArrayList<>();
        for (Question q : questions) {
            String selected = answerMap.get(q.getQuestionId());
            boolean isCorrect = selected != null && selected.equals(q.getCorrectAnswer());

            if (isCorrect)
                correctCount++;

            QuizAnswer ans = new QuizAnswer();
            ans.setQuizAttempt(attempt);
            ans.setQuestion(q);
            ans.setSelectedAnswer(selected);
            ans.setCorrect(isCorrect);
            answers.add(ans);
        }

        double score = (double) correctCount / questions.size() * 10;
        attempt.setScore(score);
        attempt.setCorrectAnswers(correctCount);
        attempt.setAnswers(answers);
        quizAttemptRepository.save(attempt);
        return buildResponse(quizTopic, questions, answerMap, correctCount, score);
    }
}
