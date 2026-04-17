//package com.antiscaq.scamdetection.service.impl;
//
//import com.antiscaq.scamdetection.dto.response.DomainAgeResponse;
//import com.antiscaq.scamdetection.service.WhoisService;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//
//import java.time.LocalDate;
//import java.time.temporal.ChronoUnit;
//
//@Service
//@RequiredArgsConstructor
//@Slf4j
//public class WhoisServiceImpl implements WhoisService {
//    private final WebClient webClient;
//
//    @Value("${whois.secret}")
//    private String secret;
//
//    @Value("${whois.url}")
//    private String baseUrl;
//
//    @Override
//    public Long getDomainAge(String domain) {
//        try {
//            DomainAgeResponse response = webClient.get()
//                    .uri(uriBuilder -> uriBuilder
//                            .path("")
//                            .queryParam("apiKey", secret)
//                            .queryParam("domainName", domain)
//                            .queryParam("outputFormat", "JSON")
//                            .build())
//                    .retrieve()
//                    .bodyToMono(DomainAgeResponse.class)
//                    .block();
//
//            if (response == null || response.getWhoisRecord() == null) {
//                return null;
//            }
//
//            String createdDate = response.getWhoisRecord().getCreatedDate();
//
//            if (createdDate == null) {
//                return null;
//            }
//
//            LocalDate created = LocalDate.parse(createdDate.substring(0, 10));
//            return ChronoUnit.DAYS.between(created, LocalDate.now());
//
//        } catch (Exception e) {
//            log.warn("WHOIS API failed for domain: {}", domain, e);
//            return null;
//        }
//    }
//}
