package com.antiscaq.scamdetection.mapper;

import com.antiscaq.scamdetection.domain.Assessment;
import com.antiscaq.scamdetection.dto.request.AssessmentCreationRequest;
import com.antiscaq.scamdetection.dto.request.AssessmentUpdateRequest;
import com.antiscaq.scamdetection.dto.response.AssessmentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface AssessmentMapper {
    @Mapping(source = "comments", target = "comments")
    @Mapping(source = "user.userId", target = "userId")
    AssessmentResponse toAssessmentResponse(Assessment assessment);
    Assessment toAssessment(AssessmentCreationRequest request);

    void updateAssessment(@MappingTarget Assessment assessment, AssessmentUpdateRequest request);
}
