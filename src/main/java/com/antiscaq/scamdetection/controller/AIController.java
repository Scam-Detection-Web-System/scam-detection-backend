package com.antiscaq.scamdetection.controller;

import com.antiscaq.scamdetection.common.response.ApiResponse;
import com.antiscaq.scamdetection.dto.response.AIResponse;
import com.antiscaq.scamdetection.service.AIService;
import com.antiscaq.scamdetection.service.FileService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/chatbot")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Tag(name = "Chatbot API", description = "Chatbot AI")
public class AIController {
    AIService aiService;
    FileService fileService;

    @PostMapping("/ask")
    public ResponseEntity<ApiResponse<AIResponse>> createBlog(@RequestPart String text,
                                                              @RequestPart(required = false) List<MultipartFile> images,
                                                              @RequestPart(required = false) String chatId) throws IOException {
        List<String> imageList = new ArrayList<>();
        if (images != null) {
            for (MultipartFile image : images) {
                if (!images.isEmpty()) {
                    String key = fileService.uploadImageChatbot(image);
                    imageList.add(key);
                }
            }
        }

        String webChatId = (chatId != null) ? chatId : "web-" + UUID.randomUUID();
        String answer = aiService.analyzePrompt(text, imageList, webChatId);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(new AIResponse(answer)));
    }
}
