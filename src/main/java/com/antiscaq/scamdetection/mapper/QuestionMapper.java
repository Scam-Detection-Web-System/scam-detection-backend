package com.antiscaq.scamdetection.mapper;

import com.antiscaq.scamdetection.domain.Question;
import com.antiscaq.scamdetection.dto.request.QuestionCreationRequest;
import com.antiscaq.scamdetection.dto.request.QuestionUpdateRequest;
import com.antiscaq.scamdetection.dto.response.QuestionResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface QuestionMapper {
    Question toQuestion(QuestionCreationRequest request);

//    @Mapping(source = "quizTopic.topicId", target = "topicId")
    QuestionResponse toQuestionResponse(Question question);

    void updateQuestion(@MappingTarget Question question, QuestionUpdateRequest request);
}
