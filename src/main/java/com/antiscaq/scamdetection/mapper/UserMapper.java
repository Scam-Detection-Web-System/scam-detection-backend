package com.antiscaq.scamdetection.mapper;

import com.antiscaq.scamdetection.domain.User;
import com.antiscaq.scamdetection.dto.request.UserCreationRequest;
import com.antiscaq.scamdetection.dto.request.UserUpdateRequest;
import com.antiscaq.scamdetection.dto.response.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {
    User toUser(UserCreationRequest request);
    UserResponse toUserResponse(User user);

    void updateUser(@MappingTarget User user, UserUpdateRequest request);
}
