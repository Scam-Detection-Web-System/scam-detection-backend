package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.dto.request.AuthenticationRequest;
import com.antiscaq.scamdetection.dto.request.IntrospectRequest;
import com.antiscaq.scamdetection.dto.request.LogoutRequest;
import com.antiscaq.scamdetection.dto.request.RefreshTokenRequest;
import com.antiscaq.scamdetection.dto.response.AuthenticationResponse;
import com.antiscaq.scamdetection.dto.response.IntrospectResponse;
import com.nimbusds.jose.JOSEException;

import java.text.ParseException;

public interface AuthenticationService {
    AuthenticationResponse authenticate(AuthenticationRequest request);
    IntrospectResponse introspect(IntrospectRequest request) throws JOSEException, ParseException;
    void logout(LogoutRequest request) throws ParseException, JOSEException;
    AuthenticationResponse refreshToken(RefreshTokenRequest request) throws ParseException, JOSEException;

}
