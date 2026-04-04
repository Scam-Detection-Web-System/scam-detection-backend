package com.antiscaq.scamdetection.service;

import com.antiscaq.scamdetection.dto.response.PredictionResultResponse;

public interface PredictionService {
    void init() throws Exception;
    PredictionResultResponse predict(String text);
}
