package com.antiscaq.scamdetection.controller;

import com.antiscaq.scamdetection.common.response.ApiResponse;
import com.antiscaq.scamdetection.dto.response.PredictionResultResponse;
import com.antiscaq.scamdetection.service.PredictionService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/predictions")
@FieldDefaults(level = AccessLevel.PRIVATE,  makeFinal = true)
public class PredictionController {
    PredictionService predictionService;

    @PostMapping("/predict")
    public ResponseEntity<ApiResponse<Map<String, Object>>> predict(@RequestBody Map<String, String> request) {
        String text = request.get("text");

        // validate input
        if (text == null || text.trim().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(400, "Văn bản đầu vào không được để trống"));
        }

        // gọi service (đã trả về PredictionResult)
        PredictionResultResponse result = predictionService.predict(text);

        // build response data
        Map<String, Object> resultData = Map.of(
                "input", text,
                "isToxic", result.isToxic(),
                "score", result.getScore(),
                "reason", result.getReason(),
                "words", result.getWords()
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Du doan thanh cong", resultData));
    }
}
