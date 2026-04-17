package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.dto.request.BlogCreationRequest;
import com.antiscaq.scamdetection.dto.request.BlogUpdateRequest;
import com.antiscaq.scamdetection.dto.response.BlogResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface BlogService {
    BlogResponse createBlog(BlogCreationRequest request, MultipartFile image) throws IOException;
    Page<BlogResponse> getBlogs(String keyword, int pageNumber, int pageSize);
    BlogResponse getBlogById(String blogId);
    BlogResponse updateBlog(String blogId, BlogUpdateRequest request, MultipartFile image) throws IOException;

}
