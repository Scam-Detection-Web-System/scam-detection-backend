package com.antiscaq.scamdetection.controller;

import com.antiscaq.scamdetection.common.response.ApiResponse;
import com.antiscaq.scamdetection.dto.request.DomainCheckRequest;
import com.antiscaq.scamdetection.dto.response.DomainCheckResponse;
import com.antiscaq.scamdetection.service.DomainService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/domains")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Tag(name = "Domain API", description = "Check domain (search)")
public class DomainController {
    DomainService domainService;

    @PostMapping("/check")
    @Operation(description = "Check scam domain")
    public ResponseEntity<ApiResponse<DomainCheckResponse>> checkDomain(@RequestBody DomainCheckRequest request) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(domainService.checkDomain(request)));
    }
}
