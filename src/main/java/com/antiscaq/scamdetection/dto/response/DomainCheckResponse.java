package com.antiscaq.scamdetection.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DomainCheckResponse {
    String domain;
    String rootDomain;
    double riskScore;
    String riskLevel;
    List<String> warnings;

//    WhoisInfo whois;
}
