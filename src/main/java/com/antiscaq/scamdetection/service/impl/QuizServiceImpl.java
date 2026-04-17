package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.domain.*;
import com.antiscaq.scamdetection.dto.request.QuizAnswerRequest;
import com.antiscaq.scamdetection.dto.request.QuizSubmitRequest;
import com.antiscaq.scamdetection.dto.response.QuestionResultResponse;
import com.antiscaq.scamdetection.dto.response.QuizAttemptResponse;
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
    QuizAttemptRepository quizAttemptRepository;

    private String quizMessage(double score) {
        if (score >= 9) return "Xuất sắc. Bạn rất khó bị lừa!";
        if (score >= 7) return "Tốt. Nhưng vẫn cần cảnh giác!";
        if (score >= 5) return "Trung bình. Dễ bị lừa nếu không chú ý!";
        return "Nguy hiểm. Bạn cần học thêm về các chiêu trò lừa đảo!";
    }

    @Override
    public QuizSubmitResponse submitQuiz(QuizSubmitRequest request) {
        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserEntityById(userId);

        QuizTopic quizTopic = quizTopicService.getQuizTopic(request.getTopicId());
        List<Question> questions = questionRepository.findByTopicId(request.getTopicId());

        Map<String, Question> questionMap = questions.stream()
                .collect(Collectors.toMap(Question::getQuestionId, q -> q));

        int correctCount = 0;
        List<QuizAnswer> answerList = new ArrayList<>();
        List<QuestionResultResponse> results = new ArrayList<>();

        for (QuizAnswerRequest ans : request.getAnswers()) {
            Question q = questionMap.get(ans.getQuestionId());
            boolean isCorrect = q.getCorrectAnswer().equalsIgnoreCase(ans.getSelectedAnswer());
            if (isCorrect) correctCount++;

            QuizAnswer quizAnswer = new QuizAnswer();
            quizAnswer.setQuestion(q);
            quizAnswer.setSelectedAnswer(ans.getSelectedAnswer());
            quizAnswer.setCorrect(isCorrect);
            answerList.add(quizAnswer);

            QuestionResultResponse result = new QuestionResultResponse();
            result.setQuestionId(q.getQuestionId());
            result.setSelectedAnswer(ans.getSelectedAnswer());
            result.setCorrectAnswer(q.getCorrectAnswer());
            result.setCorrect(isCorrect);
            results.add(result);
        }

        int total = questions.size();
        double score = (double) correctCount / total * 10;

        QuizAttempt attempt = new QuizAttempt();
        attempt.setUser(user);
        attempt.setQuizTopic(quizTopic);
        attempt.setScore(score);
        attempt.setTotalQuestions(total);
        attempt.setCorrectAnswers(correctCount);

        for (QuizAnswer qa : answerList) {
            qa.setQuizAttempt(attempt);
        }

        attempt.setAnswers(answerList);
        quizAttemptRepository.save(attempt);
        String message = quizMessage(score);

        return QuizSubmitResponse.builder()
                .topicName(quizTopic.getTopicName())
                .score(score)
                .totalQuestions(total)
                .correctAnswers(correctCount)
                .message(message)
                .results(results)
                .build();
    }

    @Override
    public List<QuizAttemptResponse> getQuizHistory() {
        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        List<QuizAttempt> attempts = quizAttemptRepository.findByUser_UserIdOrderBySubmittedAtDesc(userId);

        return attempts.stream().map(a -> {
            QuizAttemptResponse res = new QuizAttemptResponse();
            res.setAttemptId(a.getAttemptId());
            res.setScore(a.getScore());
            res.setTotalQuestions(a.getTotalQuestions());
            res.setCorrectAnswers(a.getCorrectAnswers());
            res.setSubmittedAt(a.getSubmittedAt());
            res.setTopicName(a.getQuizTopic().getTopicName());
            return res;
        }).toList();
    }
}
