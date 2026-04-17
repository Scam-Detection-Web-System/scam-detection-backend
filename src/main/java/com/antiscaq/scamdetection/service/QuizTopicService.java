package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.domain.Question;
import com.antiscaq.scamdetection.domain.QuizTopic;
import com.antiscaq.scamdetection.dto.request.QuizTopicCreationRequest;
import com.antiscaq.scamdetection.dto.request.QuizTopicUpdateRequest;
import com.antiscaq.scamdetection.dto.response.QuestionResponse;
import com.antiscaq.scamdetection.dto.response.QuizDetailResponse;
import com.antiscaq.scamdetection.dto.response.QuizTopicResponse;

import java.util.List;

public interface QuizTopicService {
    QuizTopicResponse createQuizTopic(QuizTopicCreationRequest request);
    List<QuizTopicResponse> getAllQuizTopics();
    QuizTopicResponse updateQuizTopic(String topicId, QuizTopicUpdateRequest request);
    QuizTopic getQuizTopic(String topicId);
    QuizDetailResponse getTopicDetail(String topicId);
}
