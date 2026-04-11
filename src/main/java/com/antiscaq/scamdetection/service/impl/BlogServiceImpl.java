package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.common.exception.AppException;
import com.antiscaq.scamdetection.common.exception.ErrorCode;
import com.antiscaq.scamdetection.domain.Blog;
import com.antiscaq.scamdetection.domain.User;
import com.antiscaq.scamdetection.dto.request.BlogCreationRequest;
import com.antiscaq.scamdetection.dto.request.BlogUpdateRequest;
import com.antiscaq.scamdetection.dto.response.BlogResponse;
import com.antiscaq.scamdetection.mapper.BlogMapper;
import com.antiscaq.scamdetection.repository.BlogRepository;
import com.antiscaq.scamdetection.service.BlogService;
import com.antiscaq.scamdetection.service.FileService;
import com.antiscaq.scamdetection.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BlogServiceImpl implements BlogService {
    FileService fileService;
    BlogRepository blogRepository;
    BlogMapper blogMapper;
    UserService userService;

    @Override
    @PreAuthorize("hasRole('MANAGER')")
    public BlogResponse createBlog(BlogCreationRequest request, MultipartFile image) throws IOException {
        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.getUserEntityById(userId);

        if (blogRepository.existsByTitle(request.getTitle())) {
            throw new AppException(ErrorCode.BLOG_EXISTED);
        }

        Blog blog = blogMapper.toBlog(request);
        blog.setUser(user);

        if (image != null && !image.isEmpty()) {
            String imageUrl = fileService.uploadFile(image);
            blog.setImageUrl(imageUrl);
        }
        return blogMapper.toBlogResponse(blogRepository.save(blog));
    }

    @Override
    public Page<BlogResponse> getBlogs(String keyword, int pageNumber, int pageSize) {
        Pageable  pageable = PageRequest.of(pageNumber, pageSize, Sort.by("createdAt").descending());
        Page<Blog> blogPage;

        if (keyword != null && !keyword.trim().isEmpty()) {
            blogPage = blogRepository.findByTitleContainingIgnoreCase(keyword, pageable);
        }
        else {
            blogPage = blogRepository.findAll(pageable);
        }
        return blogPage.map(blogMapper::toBlogResponse);
    }

    @Override
    @PreAuthorize("hasRole('MANAGER')")
    public BlogResponse getBlogById(String blogId) {
        Blog blog = blogRepository.findById(blogId).
                orElseThrow(() -> new AppException(ErrorCode.BLOG_NOT_EXISTED));
        return blogMapper.toBlogResponse(blog);
    }

    @Override
    @PreAuthorize("hasRole('MANAGER')")
    public BlogResponse updateBlog(String blogId, BlogUpdateRequest request, MultipartFile image) throws IOException {
        Blog blog = blogRepository.findById(blogId).
                orElseThrow(() -> new AppException(ErrorCode.BLOG_NOT_EXISTED));
        blogMapper.updateBlog(blog, request);

        if (image != null && !image.isEmpty()) {
            String imageUrl = fileService.uploadFile(image);
            blog.setImageUrl(imageUrl);
        }

        return blogMapper.toBlogResponse(blogRepository.save(blog));
    }
}
