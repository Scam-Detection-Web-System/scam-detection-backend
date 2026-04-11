package com.antiscaq.scamdetection.controller;

import com.antiscaq.scamdetection.common.response.ApiResponse;
import com.antiscaq.scamdetection.dto.request.BlogCreationRequest;
import com.antiscaq.scamdetection.dto.request.BlogUpdateRequest;
import com.antiscaq.scamdetection.dto.response.BlogResponse;
import com.antiscaq.scamdetection.service.BlogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/blogs")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Tag(name = "Blog API", description = "Quản lí blog (crud blog)")
public class BlogController {
    BlogService blogService;
    ObjectMapper objectMapper;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(description = "Tạo mới Blog")
    public ResponseEntity<ApiResponse<BlogResponse>> createBlog(@RequestPart("data") String requestJson,
            @RequestPart(value = "image", required = false) MultipartFile image) throws IOException {
        BlogCreationRequest request = objectMapper.readValue(requestJson, BlogCreationRequest.class);
        BlogResponse response = blogService.createBlog(request, image);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Blog created successfully", response));
    }

    @GetMapping
    @Operation(description = "Phân trang danh sách blog")
    public ResponseEntity<ApiResponse<Page<BlogResponse>>> getBlogs(
            @RequestParam(required = false) String keyword, @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size ){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(blogService.getBlogs(keyword, page, size)));
    }

    @GetMapping("/{blogId}")
    @Operation(description = "Tìm blog theo id")
    public ResponseEntity<ApiResponse<BlogResponse>> getBlogById(@PathVariable String blogId){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(blogService.getBlogById(blogId)));
    }

    @PutMapping(value = "/{blogId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<BlogResponse>> updateBlog(
            @PathVariable String blogId,
            @RequestPart("data") String requestJson,
            @RequestPart(value = "image", required = false) MultipartFile image) throws IOException {

        BlogUpdateRequest request = objectMapper.readValue(requestJson, BlogUpdateRequest.class);
        BlogResponse response = blogService.updateBlog(blogId, request, image);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Blog updated successfully", response));
    }
}
