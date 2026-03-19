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

    EMAIL_EXISTED(2001, "User with this email already exists", HttpStatus.BAD_REQUEST),
    USERNAME_EXISTED(2002, "User with this username already exists", HttpStatus.BAD_REQUEST),
    USER_NOT_EXISTED(2003, "User does not exists", HttpStatus.NOT_FOUND),
    USER_INACTIVE(2004, "User is inactive", HttpStatus.FORBIDDEN),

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
    OTP_REQUIRED(3003, "Otp is required", HttpStatus.BAD_REQUEST),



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
