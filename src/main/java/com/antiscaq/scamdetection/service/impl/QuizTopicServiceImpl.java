package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.common.exception.AppException;
import com.antiscaq.scamdetection.common.exception.ErrorCode;
import com.antiscaq.scamdetection.domain.Question;
import com.antiscaq.scamdetection.domain.QuizTopic;
import com.antiscaq.scamdetection.dto.request.QuizTopicCreationRequest;
import com.antiscaq.scamdetection.dto.request.QuizTopicUpdateRequest;
import com.antiscaq.scamdetection.dto.response.QuizDetailResponse;
import com.antiscaq.scamdetection.dto.response.QuizTopicResponse;
import com.antiscaq.scamdetection.mapper.QuizDetailMapper;
import com.antiscaq.scamdetection.mapper.QuizTopicMapper;
import com.antiscaq.scamdetection.repository.QuestionRepository;
import com.antiscaq.scamdetection.repository.QuizTopicRepository;
import com.antiscaq.scamdetection.service.QuestionService;
import com.antiscaq.scamdetection.service.QuizTopicService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class QuizTopicServiceImpl implements QuizTopicService {
    QuizTopicRepository quizTopicRepository;
    QuizTopicMapper  quizTopicMapper;
    QuizDetailMapper quizDetailMapper;
    QuestionRepository questionRepository;

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public QuizTopicResponse createQuizTopic(QuizTopicCreationRequest request) {
        if (quizTopicRepository.existsByTopicName(request.getTopicName())) {
            throw new AppException(ErrorCode.QUIZ_TOPIC_EXISTED);
        }

        QuizTopic quizTopic = quizTopicMapper.toQuizTopic(request);
        return quizTopicMapper.toQuizTopicResponse(quizTopicRepository.save(quizTopic));
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public List<QuizTopicResponse> getAllQuizTopics() {
        return quizTopicRepository.findAll()
                .stream()
                .map(quizTopicMapper::toQuizTopicResponse).toList();
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public QuizTopicResponse updateQuizTopic(String topicId, QuizTopicUpdateRequest request) {
        QuizTopic quizTopic = quizTopicRepository.findById(topicId)
                .orElseThrow(() -> new AppException(ErrorCode.QUIZ_TOPIC_NOT_EXISTED));

        quizTopicMapper.updateQuizTopic(quizTopic, request);
        return quizTopicMapper.toQuizTopicResponse(quizTopicRepository.save(quizTopic));
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public QuizTopic getQuizTopic(String topicId) {
        return quizTopicRepository.findById(topicId)
                .orElseThrow(() -> new AppException(ErrorCode.QUIZ_TOPIC_NOT_EXISTED));
    }

    @Override
    public QuizDetailResponse getTopicDetail(String topicId) {
        QuizTopic quizTopic = quizTopicRepository.findById(topicId)
                .orElseThrow(() -> new AppException(ErrorCode.QUIZ_TOPIC_NOT_EXISTED));

        List<Question> questions = questionRepository.findByTopicId(topicId);
        quizTopic.setQuestions(questions);
        return quizDetailMapper.toQuizDetailResponse(quizTopic);
    }
}
