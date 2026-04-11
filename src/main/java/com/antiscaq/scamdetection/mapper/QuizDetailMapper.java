package com.antiscaq.scamdetection.mapper;

import com.antiscaq.scamdetection.domain.Question;
import com.antiscaq.scamdetection.domain.QuizTopic;
import com.antiscaq.scamdetection.dto.response.QuestionResponse;
import com.antiscaq.scamdetection.dto.response.QuizDetailResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface QuizDetailMapper {

    @Mapping(target = "questions", source = "questions")
    QuizDetailResponse toQuizDetailResponse(QuizTopic quizTopic);

    QuestionResponse toQuestionResponse(Question question);
}
