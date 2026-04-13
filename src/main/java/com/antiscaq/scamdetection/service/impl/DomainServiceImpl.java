package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.common.exception.AppException;
import com.antiscaq.scamdetection.common.exception.ErrorCode;
import com.antiscaq.scamdetection.configuration.DomainDataLoader;
import com.antiscaq.scamdetection.dto.request.DomainCheckRequest;
import com.antiscaq.scamdetection.dto.response.DomainCheckResponse;
import com.antiscaq.scamdetection.service.DomainService;
import com.google.common.net.InternetDomainName;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import javax.net.ssl.*;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateExpiredException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DomainServiceImpl implements DomainService {
    private final DomainDataLoader loader;
//    private static final int THRESHOLD = 5;

    @Override
    public DomainCheckResponse checkDomain(DomainCheckRequest request) {
        if (request.getDomain() == null || request.getDomain().isBlank()) {
            throw new AppException(ErrorCode.DOMAIN_NOT_PROVIDED);
        }

        String host = extractHost(request.getDomain());
        String rootDomain = extractRootDomain(host);
        List<String> warnings = new ArrayList<>();
        double score = 0;

        score += checkHttpsAndSsl(host, warnings);
        score += checkTld(rootDomain, warnings);
        score += checkKeyword(host, warnings);
        score += checkSubdomain(host, warnings);
        score += checkLength(rootDomain, warnings);
        score += checkPattern(rootDomain, warnings);
        score += checkTypo(rootDomain, warnings);
        score += checkTrustedDomain(rootDomain, warnings);

        score = normalizeScore(score);

        return DomainCheckResponse.builder()
                .domain(host)
                .rootDomain(rootDomain)
                .riskScore(score)
                .riskLevel(getRiskLevel(score))
                .warnings(warnings)
                .build();
    }

    private String extractHost(String input) {
        try {
            if (!input.startsWith("http")) {
                input = "http://" + input;
            }
            URI uri = new URI(input);
            return uri.getHost();
        } catch (Exception e) {
            throw new AppException(ErrorCode.INVALID_DOMAIN);
        }
    }

    private String extractRootDomain(String host) {
        try {
            InternetDomainName domain = InternetDomainName.from(host);
            return domain.topPrivateDomain().toString();
        } catch (Exception e) {
            throw new AppException(ErrorCode.INVALID_DOMAIN);
        }
    }

    private String getRiskLevel(double score) {
        if (score <= 2) return "AN TOÀN";
        if (score <= 5) return "ĐÁNG NGỜ";
        return "NGUY HIỂM";
    }

    private int checkTrustedDomain(String rootDomain, List<String> warnings) {
        if (loader.getTrustedDomains().contains(rootDomain)) {
            warnings.add("Tên miền thuộc danh sách uy tín");
            return -2;
        }
        return 0;
    }

    private int checkHttpsAndSsl(String host, List<String> warnings) {
        SSLSocket socket = null;
        try {
            SSLContext context = SSLContext.getInstance("TLS");
            context.init(null, null, new SecureRandom());
            SSLSocketFactory factory = context.getSocketFactory();

            socket = (SSLSocket) factory.createSocket();
            socket.connect(new InetSocketAddress(host, 443), 3000);
            socket.setSoTimeout(3000);
            socket.startHandshake();

            SSLSession session = socket.getSession();
            Certificate[] certs = session.getPeerCertificates();
            X509Certificate cert = (X509Certificate) certs[0];
            cert.checkValidity();
            return 0;
        }
        catch (SSLHandshakeException e) {
            warnings.add("Chứng chỉ SSL không hợp lệ");
            return 3;
        }
        catch (CertificateExpiredException e) {
            warnings.add("Chứng chỉ SSL đã hết hạn");
            return 3;
        }
        catch (IOException e) {
            warnings.add("Tên miền không hỗ trợ HTTPS");
            return 3;
        }
        catch (Exception e) {
            warnings.add("Không thể kiểm tra SSL");
            return 2;
        }
        finally {
            try {
                if (socket != null)
                    socket.close();
            } catch (IOException ignored) {}
        }
    }

    private int checkTld(String domain, List<String> warnings) {
        String tld = domain.substring(domain.lastIndexOf("."));
        if (loader.getTldRisk().get("highRisk").contains(tld)) {
            warnings.add("Tên miền cấp cao (TLD) có rủi ro cao: " + tld);
            return 2;
        }

        if (loader.getTldRisk().get("mediumRisk").contains(tld)) {
            warnings.add("Tên miền cấp cao (TLD) có rủi ro trung bình: " + tld);
            return 1;
        }

        return 0;
    }

    private int checkKeyword(String host, List<String> warnings) {
        List<String> keywords = List.of("login", "secure", "verify", "account", "bank");
        int count = 0;
        for (String k : keywords) {
            if (host.contains(k)) {
                warnings.add("Chứa từ khóa đáng ngờ: " + k);
                count++;
            }
        }
        return Math.min(count, 2);
    }

    private int checkSubdomain(String host, List<String> warnings) {
        if (host.split("\\.").length > 4) {
            warnings.add("Tên miền có quá nhiều cấp (subdomain)");
            return 1;
        }
        return 0;
    }

    private int checkLength(String domain, List<String> warnings) {
        if (domain.length() > 25) {
            warnings.add("Tên miền quá dài");
            return 1;
        }
        return 0;
    }

    private int checkPattern(String domain, List<String> warnings) {
        int score = 0;

        long digits = domain.chars().filter(Character::isDigit).count();
        if (digits >= 3) {
            warnings.add("Tên miền chứa nhiều số bất thường");
            score++;
        }

        long hyphens = domain.chars().filter(ch -> ch == '-').count();
        if (hyphens >= 2) {
            warnings.add("Tên miền chứa nhiều dấu gạch ngang");
            score++;
        }

        return score;
    }

    private int levenshtein(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];
        for (int i = 0; i <= a.length(); i++) dp[i][0] = i;
        for (int j = 0; j <= b.length(); j++) dp[0][j] = j;

        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                dp[i][j] = Math.min(
                        Math.min(dp[i - 1][j] + 1, dp[i][j - 1] + 1),
                        dp[i - 1][j - 1] + (a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1)
                );
            }
        }
        return dp[a.length()][b.length()];
    }


    private int checkTypo(String domain, List<String> warnings) {
        for (String trusted : loader.getTrustedDomains()) {
            int d = levenshtein(domain, trusted);
            if (d > 0 && d <= 2) {
                warnings.add("Tên miền giống với: " + trusted);
                return 2;
            }
        }
        return 0;
    }

    private double normalizeScore(double score) {
        return Math.max(0, Math.min(score, 10));
    }
}
