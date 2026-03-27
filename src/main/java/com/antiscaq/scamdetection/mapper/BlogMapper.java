package com.antiscaq.scamdetection.mapper;

import com.antiscaq.scamdetection.domain.Blog;
import com.antiscaq.scamdetection.dto.request.BlogCreationRequest;
import com.antiscaq.scamdetection.dto.request.BlogUpdateRequest;
import com.antiscaq.scamdetection.dto.request.UserUpdateRequest;
import com.antiscaq.scamdetection.dto.response.BlogResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface BlogMapper {
    Blog toBlog(BlogCreationRequest request);

    @Mapping(source = "user.userId", target = "userId")
    BlogResponse toBlogResponse(Blog blog);

    void updateBlog(@MappingTarget Blog blog, BlogUpdateRequest request);
}
