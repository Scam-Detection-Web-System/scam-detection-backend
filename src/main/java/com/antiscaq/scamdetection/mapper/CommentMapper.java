package com.antiscaq.scamdetection.mapper;

import com.antiscaq.scamdetection.domain.Comment;
import com.antiscaq.scamdetection.dto.request.CommentCreationRequest;
import com.antiscaq.scamdetection.dto.response.CommentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CommentMapper {
    @Mapping(source = "user.userId", target = "userId")
    @Mapping(source = "assessment.assessmentId", target = "assessmentId")
    CommentResponse toCommentResponse(Comment comment);
    Comment toComment(CommentCreationRequest request);

}
