package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.service.TrustedDomainService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

@Getter
@Service
public class TrustedDomainServiceImpl implements TrustedDomainService {
    private Set<String> trustedDomains;

    @Override
    @PostConstruct
    public void loadTrustedDomains() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = getClass()
                .getResourceAsStream("/domain/trusted_domains.json");

        JsonNode root = mapper.readTree(is);
        trustedDomains = new HashSet<>();

        for (JsonNode node : root.get("domains")) {
            trustedDomains.add(node.asText());
        }
    }

}
