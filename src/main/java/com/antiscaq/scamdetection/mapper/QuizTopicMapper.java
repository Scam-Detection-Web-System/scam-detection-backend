package com.antiscaq.scamdetection.mapper;

import com.antiscaq.scamdetection.domain.QuizTopic;
import com.antiscaq.scamdetection.dto.request.QuizTopicCreationRequest;
import com.antiscaq.scamdetection.dto.request.QuizTopicUpdateRequest;
import com.antiscaq.scamdetection.dto.response.QuizTopicResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface QuizTopicMapper {
    QuizTopic toQuizTopic(QuizTopicCreationRequest request);
    QuizTopicResponse toQuizTopicResponse(QuizTopic quizTopic);
    void updateQuizTopic(@MappingTarget QuizTopic quizTopic, QuizTopicUpdateRequest request);
}
