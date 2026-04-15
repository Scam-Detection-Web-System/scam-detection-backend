package com.antiscaq.scamdetection.common.exception;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(9999, "Uncategorized error", HttpStatus.INTERNAL_SERVER_ERROR),
    INVALID_KEY(9998, "Uncategorized error", HttpStatus.BAD_REQUEST),

    INVALID_AUTHENTICATION(1001, "Invalid credentials", HttpStatus.UNAUTHORIZED),
    INVALID_LOGIN_REQUEST(1002, "Username or password wrong", HttpStatus.BAD_REQUEST),
    UNAUTHENTICATED(1003, "Unauthenticated", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(1004, "You do not have permission to access", HttpStatus.FORBIDDEN),
    USER_NOT_VERIFIED(1005, "Please verify your email before logging in", HttpStatus.FORBIDDEN),
    FORBIDDEN(1006, "You do not have permission", HttpStatus.FORBIDDEN),


    EMAIL_EXISTED(2001, "User with this email already exists", HttpStatus.BAD_REQUEST),
    USERNAME_EXISTED(2002, "User with this username already exists", HttpStatus.BAD_REQUEST),
    USER_NOT_EXISTED(2003, "User does not exists", HttpStatus.NOT_FOUND),
    USER_INACTIVE(2004, "User is inactive", HttpStatus.FORBIDDEN),
    USER_SUSPENDED(2005, "User has been suspended", HttpStatus.FORBIDDEN),
    USER_DELETED(2006, "User has been deleted", HttpStatus.GONE),

    PASSWORD_INVALID(3001, "Password must be at least 8 characters", HttpStatus.BAD_REQUEST),
    USERNAME_REQUIRED(3002, "Username is required", HttpStatus.BAD_REQUEST),
    EMAIL_REQUIRED(3003, "Email is required", HttpStatus.BAD_REQUEST),
    INVALID_EMAIL(3004, "Email is invalid", HttpStatus.BAD_REQUEST),
    GENDER_REQUIRED(3005, "Gender is required", HttpStatus.BAD_REQUEST),
    PASSWORD_REQUIRED(3006, "Password is required", HttpStatus.BAD_REQUEST),
    PASSWORD_INCORRECT(3007, "Old password is incorrect", HttpStatus.BAD_REQUEST),
    PASSWORD_CONFIRM_NOT_MATCH(3008, "Password confirmation does not match", HttpStatus.BAD_REQUEST),
    PASSWORD_SAME_AS_OLD(3009, "New password must be different from old password", HttpStatus.BAD_REQUEST),


    OTP_EXPIRED(4001, "OTP has expired", HttpStatus.BAD_REQUEST),
    OTP_INVALID(4002, "OTP is invalid", HttpStatus.BAD_REQUEST),
    OTP_MAX_ATTEMPT(4003, "Too many attempts. Try again later", HttpStatus.BAD_REQUEST),
    OTP_RESEND_COOLDOWN(4004, "Please wait before requesting another OTP", HttpStatus.BAD_REQUEST),
    OTP_RATE_LIMIT(4005, "Too many OTP requests", HttpStatus.BAD_REQUEST),
    EMAIL_SEND_FAILED(4006, "Failed to send email", HttpStatus.INTERNAL_SERVER_ERROR),
    EMAIL_ALREADY_VERIFIED(4007, "Email has already verified", HttpStatus.BAD_REQUEST),
    OTP_REQUIRED(4008, "Otp is required", HttpStatus.BAD_REQUEST),

    FILE_REQUIRED(5000, "File is required", HttpStatus.BAD_REQUEST),
    FILE_TOO_LARGE(5001, "File size must be <= 5MB", HttpStatus.BAD_REQUEST),
    INVALID_FILE_TYPE(5002, "Only JPG, PNG, WEBP images are allowed", HttpStatus.BAD_REQUEST),
    UPLOAD_FAILED(5003, "Failed to upload file", HttpStatus.INTERNAL_SERVER_ERROR),
    IMAGE_SIZE_INVALID(5004, "Upload maximum 3 photos", HttpStatus.BAD_REQUEST),

    BLOG_NOT_FOUND(6000, "Blog not found", HttpStatus.NOT_FOUND),
    BLOG_TITLE_REQUIRED(6001, "Title is required", HttpStatus.BAD_REQUEST),
    BLOG_CONTENT_REQUIRED(6002, "Content is required", HttpStatus.BAD_REQUEST),
    BLOG_LABEL_INVALID(6003, "Invalid blog label", HttpStatus.BAD_REQUEST),
    BLOG_EXISTED(6004, "Blog already exists", HttpStatus.BAD_REQUEST),
    BLOG_NOT_EXISTED(6005, "Blog does not exist", HttpStatus.BAD_REQUEST),

    PHONE_NUMBER_REQUIRED(7000, "Phone number is required", HttpStatus.BAD_REQUEST),
    PHONE_NUMBER_INVALID(7001, "Phone number is not in the correct format ", HttpStatus.BAD_REQUEST),
    CONTENT_REQUIRED(7002, "Content is required", HttpStatus.BAD_REQUEST),
    CONTENT_SIZE(7003, "Content cannot exceed 500 characters", HttpStatus.BAD_REQUEST),
    DUPLICATE_REPORT(7004, "You have already reported this number", HttpStatus.BAD_REQUEST),
    DAILY_LIMIT_EXCEEDED(7005, "You are only allowed to report a maximum of 4 numbers per day",  HttpStatus.BAD_REQUEST),
    PHONE_REPORT_NOT_EXISTED(7006, "Report does not exist", HttpStatus.BAD_REQUEST),
    MODEL_PREDICTION_NOT_EXISTED(7007, "Model prediction not found", HttpStatus.NOT_FOUND),

    QUIZ_TOPIC_EXISTED(8000, "Topic already exists", HttpStatus.BAD_REQUEST),
    QUIZ_TOPIC_NOT_EXISTED(8001, "Topic does not exist", HttpStatus.BAD_REQUEST),
    INVALID_CORRECT_ANSWER(8002, "Correct answer must be A/B/C/D", HttpStatus.BAD_REQUEST),
    QUESTION_NOT_EXISTED(8003,"Question does not exist", HttpStatus.BAD_REQUEST),
    QUESTION_EXISTED(8004, "Question already existed", HttpStatus.BAD_REQUEST),

    ASSESSMENT_NOT_EXISTED(9000, "Assessment does not exist", HttpStatus.BAD_REQUEST),
    ASSESSMENT_PHONE_NUMBER_EXISTED(9001, "Assessment with this phone number already exists", HttpStatus.BAD_REQUEST),
    INVALID_DOMAIN(9002, "Invalid domain format", HttpStatus.BAD_REQUEST),
    DOMAIN_NOT_FOUND(9003, "Domain not found", HttpStatus.NOT_FOUND),
    SSL_CHECK_FAILED(9004, "SSL check failed",  HttpStatus.INTERNAL_SERVER_ERROR),
    DOMAIN_NOT_PROVIDED(9005, "Domain must not be empty", HttpStatus.BAD_REQUEST),
    SSL_CONNECTION_FAILED(9006, "SSL connection failed",  HttpStatus.BAD_GATEWAY),
    ;

    int code;
    String message;
    HttpStatusCode httpStatusCode;

    ErrorCode(int code, String message, HttpStatusCode httpStatusCode) {
        this.code = code;
        this.message = message;
        this.httpStatusCode = httpStatusCode;
    }
}
