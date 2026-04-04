package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.common.exception.AppException;
import com.antiscaq.scamdetection.common.exception.ErrorCode;
import com.antiscaq.scamdetection.domain.Assessment;
import com.antiscaq.scamdetection.domain.Comment;
import com.antiscaq.scamdetection.domain.User;
import com.antiscaq.scamdetection.dto.request.CommentCreationRequest;
import com.antiscaq.scamdetection.dto.response.CommentResponse;
import com.antiscaq.scamdetection.mapper.CommentMapper;
import com.antiscaq.scamdetection.repository.AssessmentRepository;
import com.antiscaq.scamdetection.repository.CommentRepository;
import com.antiscaq.scamdetection.service.CommentService;
import com.antiscaq.scamdetection.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Transactional
public class CommentServiceImpl implements CommentService {
    CommentRepository commentRepository;
    CommentMapper commentMapper;
    AssessmentRepository assessmentRepository;
    UserService userService;

    @Override
    public CommentResponse createComment(CommentCreationRequest request, String assessmentId) {
        Assessment assessment = assessmentRepository.findById(assessmentId)
                .orElseThrow(() -> new AppException(ErrorCode.ASSESSMENT_NOT_EXISTED));

        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserEntityById(userId);

        Comment comment = commentMapper.toComment(request);
        comment.setAssessment(assessment);
        comment.setUser(user);
        return commentMapper.toCommentResponse(commentRepository.save(comment));
    }

    @Override
    public Page<CommentResponse> getCommentsByAssessmentId(String assessmentId, int page, int size) {
        assessmentRepository.findById(assessmentId)
                .orElseThrow(() -> new AppException(ErrorCode.ASSESSMENT_NOT_EXISTED));

        Page<Comment> comments = commentRepository.findByAssessment_AssessmentId(assessmentId,
                        PageRequest.of(page, size, Sort.by("createdAt").descending()));
        return comments.map(commentMapper::toCommentResponse);
    }
}
