package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.common.enums.Role;
import com.antiscaq.scamdetection.dto.request.*;
import com.antiscaq.scamdetection.dto.response.AuthenticationResponse;
import com.antiscaq.scamdetection.dto.response.IntrospectResponse;
import com.nimbusds.jose.JOSEException;

import java.text.ParseException;

public interface AuthenticationService {
    AuthenticationResponse authenticate(AuthenticationRequest request);
    IntrospectResponse introspect(IntrospectRequest request) throws JOSEException, ParseException;
    void logout(LogoutRequest request) throws ParseException, JOSEException;
    AuthenticationResponse refreshToken(RefreshTokenRequest request) throws ParseException, JOSEException;
    void createUserAccount(UserCreationRequest request, Role role);
    void verifyEmail(String email, String otp);
    void resendOtp(String email);
    void changePassword(PasswordUpdateRequest request);
    void resetPassword(ResetPasswordRequest request);
    void forgotPassword(OtpRequest request);
}
