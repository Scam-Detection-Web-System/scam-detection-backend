//package com.antiscaq.scamdetection.service.impl;
//
//import com.antiscaq.scamdetection.common.exception.AppException;
//import com.antiscaq.scamdetection.common.exception.ErrorCode;
//import com.antiscaq.scamdetection.dto.response.DomainResponse;
//import com.antiscaq.scamdetection.service.DomainService;
//import com.antiscaq.scamdetection.service.TrustedDomainService;
//import com.antiscaq.scamdetection.service.WhoisService;
//import lombok.AccessLevel;
//import lombok.RequiredArgsConstructor;
//import lombok.experimental.FieldDefaults;
//import org.springframework.stereotype.Service;
//
//import javax.net.ssl.HttpsURLConnection;
//import java.io.BufferedReader;
//import java.io.InputStreamReader;
//import java.net.URI;
//import java.net.URL;
//import java.time.LocalDate;
//import java.time.temporal.ChronoUnit;
//import java.util.ArrayList;
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//@FieldDefaults(level = AccessLevel.PRIVATE,  makeFinal = true)
//public class DomainServiceImpl implements DomainService {
//    TrustedDomainService trustedDomainService;
//    WhoisService whoisService;
//
//    @Override
//    public DomainResponse checkDomain(String input) {
//        return null;
//    }
//
//    // normalize domain
//    private String normalize(String domain) {
//        domain = domain.toLowerCase().trim();
//        if (!domain.matches("^[a-z0-9.-]+$")) {
//            throw new AppException(ErrorCode.INVALID_DOMAIN);
//        }
//
//        return domain.replace("http://", "")
//                .replace("https://", "")
//                .split("/")[0];
//    }
//
//    // extract root domain
//    private String extractRootDomain(String domain) {
//        String[] parts = domain.split("\\.");
//        if (parts.length >= 2) {
//            return parts[parts.length - 2] + "." + parts[parts.length - 1];
//        }
//        return domain;
//    }
//
//    // check HTTPS và SSL cert
//    private boolean checkSSL(String domain) {
//        try {
//            URI uri = new URI("https://" + domain);
//            URL url = uri.toURL();
//
//            HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
//            conn.setConnectTimeout(3000);
//            conn.connect();
//            return true;
//        } catch (Exception e) {
//            throw new AppException(ErrorCode.SSL_CHECK_FAILED);
//        }
//    }
//
//    // check similar domain (dùng Levenshtein distance)
//    private List<String> findSimilarDomains(String domain) throws Exception {
//
//        List<String> result = new ArrayList<>();
//
//        for (String trusted : trustedDomainService.loadTrustedDomains()) {
//            int dist = levenshtein(domain, trusted);
//
//            if (dist > 0 && dist <= 2) {
//                result.add(trusted);
//            }
//        }
//
//        return result;
//    }
//
//    private int levenshtein(String a, String b) {
//        int[][] dp = new int[a.length()+1][b.length()+1];
//        for (int i = 0; i <= a.length(); i++) dp[i][0] = i;
//        for (int j = 0; j <= b.length(); j++) dp[0][j] = j;
//
//        for (int i = 1; i <= a.length(); i++) {
//            for (int j = 1; j <= b.length(); j++) {
//                int cost = a.charAt(i-1) == b.charAt(j-1) ? 0 : 1;
//
//                dp[i][j] = Math.min(
//                        Math.min(dp[i-1][j] + 1, dp[i][j-1] + 1),
//                        dp[i-1][j-1] + cost
//                );
//            }
//        }
//        return dp[a.length()][b.length()];
//    }
//
//    private int calculateRiskScore(boolean hasSSL, Long age, boolean subdomain, List<String> similar) {
//        int score = 0;
//
//        if (!hasSSL)
//            score += 30;
//
//        if (age == null) {
//            score += 20;
//        } else if (age < 30) {
//            score += 40;
//        }
//        if (subdomain)
//            score += 20;
//
//        if (!similar.isEmpty())
//            score += 40;
//        return Math.min(score, 100);
//    }
//
//    private String mapRiskLevel(int score) {
//        if (score >= 70) return "HIGH";
//        if (score >= 40) return "MEDIUM";
//        return "LOW";
//    }
//}
