package com.antiscaq.scamdetection.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DomainResponse {
    String domain;
    String rootDomain;
    int riskScore;
    String riskLevel;
    boolean hasSSL;
    long domainAgeDays;
    boolean suspiciousSubdomain;
    boolean similarToTrusted;
    List<String> matchedTrustedDomains;
}
