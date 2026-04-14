package com.antiscaq.scamdetection.service;

import java.util.List;

public interface AIService {
    String analyzePrompt(String prompt, List<String> imageUrls, String chatId);
}
