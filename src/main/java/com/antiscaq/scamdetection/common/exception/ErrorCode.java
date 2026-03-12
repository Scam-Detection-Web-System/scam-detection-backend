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

    INVALID_AUTHENTICATION(1001, "Invalid credentials", HttpStatus.UNAUTHORIZED),
    INVALID_LOGIN_REQUEST(1002, "Username or password wrong", HttpStatus.BAD_REQUEST),
    UNAUTHENTICATED(1003, "Unauthenticated", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(1004, "You do not have permission to access", HttpStatus.FORBIDDEN),

    EMAIL_EXISTED(2001, "User with this email already exists", HttpStatus.BAD_REQUEST),
    USERNAME_EXISTED(2002, "User with this username already exists", HttpStatus.BAD_REQUEST),
    USER_NOT_EXISTED(2003, "User does not exists", HttpStatus.NOT_FOUND),
    USER_INACTIVE(2004, "User is inactive", HttpStatus.FORBIDDEN),

    USERNAME_INVALID(3001, "Username must be at least 3 characters", HttpStatus.BAD_REQUEST),
    PASSWORD_INVALID(3002, "Password must be at least 8 characters", HttpStatus.BAD_REQUEST),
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
