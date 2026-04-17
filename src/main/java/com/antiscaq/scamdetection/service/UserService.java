package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.common.enums.Role;
import com.antiscaq.scamdetection.domain.User;
import com.antiscaq.scamdetection.dto.request.UserCreationRequest;
import com.antiscaq.scamdetection.dto.request.UserUpdateRequest;
import com.antiscaq.scamdetection.dto.request.UserUpdateStatusRequest;
import com.antiscaq.scamdetection.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserCreationRequest request, Role role);
    List<UserResponse> getAllUsers();
    UserResponse getUserById(String userId);
    UserResponse updateUser(String userId, UserUpdateRequest request);
    UserResponse getMyInfo();
    UserResponse updateUserStatus(String userId, UserUpdateStatusRequest request);
    User getUserEntityById(String userId);
    List<UserResponse> getAllManagers();
    List<UserResponse> getAllModerators();
}
