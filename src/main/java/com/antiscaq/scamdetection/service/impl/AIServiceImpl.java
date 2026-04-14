package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.dto.request.AIRequest;
import com.antiscaq.scamdetection.dto.response.AIResponse;
import com.antiscaq.scamdetection.service.AIService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AIServiceImpl implements AIService {
    WebClient webClient;

    @NonFinal
    @Value("${ai.service.url}")
    String aiServiceUrl;

    @Override
    public String analyzePrompt(String text, List<String> imageUrls, String chatId) {
        AIRequest request = new AIRequest("web", chatId, text, imageUrls);

        AIResponse response = webClient.post()
                .uri(aiServiceUrl + "/analyze")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(AIResponse.class)
                .block();
        return response.getAnswer();
    }
}
