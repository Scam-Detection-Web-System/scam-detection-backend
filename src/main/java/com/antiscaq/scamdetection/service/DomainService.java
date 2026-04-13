package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.dto.request.DomainCheckRequest;
import com.antiscaq.scamdetection.dto.response.DomainCheckResponse;

public interface DomainService {
    DomainCheckResponse checkDomain(DomainCheckRequest request);
}
