package com.antiscaq.scamdetection.configuration;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Component
@Getter
public class DomainDataLoader {
    private Set<String> trustedDomains;
    private Map<String, List<String>> tldRisk;

    @PostConstruct
    public void init() throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        InputStream domainStream = new ClassPathResource("/domain/trusted_domains.json").getInputStream();
        JsonNode domainNode = mapper.readTree(domainStream);
        trustedDomains = new HashSet<>();
        domainNode.get("domains").forEach(d -> trustedDomains.add(d.asText()));

        InputStream tldStream = new ClassPathResource("/domain/tld-risk.json").getInputStream();
        tldRisk = mapper.readValue(tldStream, new TypeReference<>() {});
    }
}
