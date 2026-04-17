package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.dto.response.DomainResponse;

public interface DomainService {
    DomainResponse checkDomain(String input);
}
