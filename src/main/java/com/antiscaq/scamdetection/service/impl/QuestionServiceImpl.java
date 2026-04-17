package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.common.exception.AppException;
import com.antiscaq.scamdetection.common.exception.ErrorCode;
import com.antiscaq.scamdetection.domain.Question;
import com.antiscaq.scamdetection.domain.QuizTopic;
import com.antiscaq.scamdetection.dto.request.QuestionCreationRequest;
import com.antiscaq.scamdetection.dto.request.QuestionUpdateRequest;
import com.antiscaq.scamdetection.dto.response.QuestionResponse;
import com.antiscaq.scamdetection.mapper.QuestionMapper;
import com.antiscaq.scamdetection.repository.QuestionRepository;
import com.antiscaq.scamdetection.service.QuestionService;
import com.antiscaq.scamdetection.service.QuizTopicService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class QuestionServiceImpl implements QuestionService {
    QuestionRepository questionRepository;
    QuestionMapper questionMapper;
    QuizTopicService quizTopicService;

    private void validateCorrectAnswer(String answer) {
        if (!List.of("A", "B", "C", "D").contains(answer)) {
            throw new AppException(ErrorCode.INVALID_CORRECT_ANSWER);
        }
    }

    @Override
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public List<QuestionResponse> createQuestion(String topicId, List<QuestionCreationRequest> requests) {
        QuizTopic quizTopic = quizTopicService.getQuizTopic(topicId);
        List<Question> questions = new ArrayList<>();

        for (QuestionCreationRequest request : requests) {
            validateCorrectAnswer(request.getCorrectAnswer());
            if (questionRepository.existsByContent(request.getContent())) {
                throw new AppException(ErrorCode.QUESTION_EXISTED);
            }

            Question question = questionMapper.toQuestion(request);
            question.setQuizTopic(quizTopic);
            questions.add(question);
        }

        List<Question> savedQuestions = questionRepository.saveAll(questions);
        return savedQuestions.stream()
                .map(questionMapper::toQuestionResponse)
                .toList();
    }

    @Override
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public QuestionResponse updateQuestion(String questionId, QuestionUpdateRequest request) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new AppException(ErrorCode.QUESTION_NOT_EXISTED));

        questionMapper.updateQuestion(question, request);
        return questionMapper.toQuestionResponse(questionRepository.save(question));
    }
}
