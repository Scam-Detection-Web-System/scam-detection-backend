package com.antiscaq.scamdetection.controller;

import com.antiscaq.scamdetection.common.enums.Role;
import com.antiscaq.scamdetection.common.response.ApiResponse;
import com.antiscaq.scamdetection.dto.request.UserCreationRequest;
import com.antiscaq.scamdetection.dto.request.UserUpdateRequest;
import com.antiscaq.scamdetection.dto.request.UserUpdateStatusRequest;
import com.antiscaq.scamdetection.dto.response.UserResponse;
import com.antiscaq.scamdetection.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Tag(name = "User API", description = "Quản lí user (crud user)")
public class UserController {
    UserService userService;

    @PostMapping()
    @Operation(description = "Tạo mới User (admin)")
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@RequestBody @Valid UserCreationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("User created successfully", userService.createUser(request, Role.USER)));
    }

    @PostMapping("/manager")
    @Operation(description = "Tạo mới Manager (admin)")
    public ResponseEntity<ApiResponse<UserResponse>> createManager(@RequestBody @Valid UserCreationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Manager created successfully", userService.createUser(request, Role.MANAGER)));
    }

    @PostMapping("/moderator")
    @Operation(description = "Tạo mới Moderator (Manager and Admin)")
    public ResponseEntity<ApiResponse<UserResponse>> createModerator(@RequestBody @Valid UserCreationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Moderator created successfully", userService.createUser(request, Role.MODERATOR)));
    }

    @GetMapping
    @Operation(description = "Lấy danh sách toàn bộ user (admin)")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(userService.getAllUsers()));
    }

    @GetMapping("/manager")
    @Operation(description = "Lấy danh sách toàn bộ manager (admin)")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllManagers(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(userService.getAllManagers()));
    }

    @GetMapping("/moderator")
    @Operation(description = "Lấy danh sách toàn bộ moderator (admin)")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllModerators(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(userService.getAllModerators()));
    }

    @GetMapping("/{userId}")
    @Operation(description = "Lấy thông tin user theo id (admin)")
    public ResponseEntity<ApiResponse<UserResponse>> getUser(@PathVariable String userId){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(userService.getUserById(userId)));
    }

    @PutMapping("/{userId}")
    @Operation(description = "Update thông tin user theo id")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(@PathVariable String userId, @RequestBody UserUpdateRequest request){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("User updated successfully",userService.updateUser(userId, request)));
    }

    @PutMapping("/status/{userId}")
    @Operation(description = "Update status user theo id")
    public ResponseEntity<ApiResponse<UserResponse>> updateUserStatus(@PathVariable String userId, @RequestBody UserUpdateStatusRequest request){
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("User updated successfully",userService.updateUserStatus(userId,  request)));
    }
}
