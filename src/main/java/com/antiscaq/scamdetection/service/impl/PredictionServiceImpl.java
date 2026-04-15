package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.common.exception.AppException;
import com.antiscaq.scamdetection.common.exception.ErrorCode;
import com.antiscaq.scamdetection.dto.response.PredictionResultResponse;
import com.antiscaq.scamdetection.service.PredictionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class PredictionServiceImpl implements PredictionService {
    private Map<String, Integer> vocabulary;
    private double[] idf;
    private double[][] coefficients;
    private double[] intercept;
    private List<Integer> classes;

    // Map ngược để tìm từ nhanh chóng khi tính contribution
    private Map<Integer, String> reverseVocabulary;

    private static final Pattern TOKEN_PATTERN =
            Pattern.compile("\\b[\\p{L}0-9_]{2,}\\b", Pattern.UNICODE_CHARACTER_CLASS);

    @PostConstruct
    public void init() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = getClass().getResourceAsStream("/train_data/model.json");
        if (is == null)
            throw new AppException(ErrorCode.MODEL_PREDICTION_NOT_EXISTED);

        Map<String, Object> data = mapper.readValue(is, Map.class);

        this.vocabulary = (Map<String, Integer>) data.get("vocabulary");
        this.idf = convertList(data.get("idf"));
        this.intercept = convertList(data.get("intercept"));
        this.classes = (List<Integer>) data.get("classes");

        // Tạo Map ngược để tra cứu từ Index -> Word nhanh hơn
        this.reverseVocabulary = new HashMap<>();
        for (Map.Entry<String, Integer> entry : vocabulary.entrySet()) {
            reverseVocabulary.put(entry.getValue(), entry.getKey());
        }

        List<List<Number>> coefList = (List<List<Number>>) data.get("coefficients");
        this.coefficients = new double[coefList.size()][coefList.get(0).size()];
        for (int i = 0; i < coefList.size(); i++) {
            for (int j = 0; j < coefList.get(i).size(); j++) {
                this.coefficients[i][j] = coefList.get(i).get(j).doubleValue();
            }
        }

        System.out.println("Model Ready. Vocabulary size: " + vocabulary.size());
    }

    public PredictionResultResponse predict(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new PredictionResultResponse(false, 0.0, "Empty input", new ArrayList<>());
        }

        double[] tfidfVector = transform(text);
        double score = intercept[0];

        // Chỉ duyệt qua những từ CÓ XUẤT HIỆN trong câu (tfidf > 0)
        Map<String, Double> contributions = new HashMap<>();

        for (int i = 0; i < tfidfVector.length; i++) {
            if (tfidfVector[i] > 0) {
                double contrib = tfidfVector[i] * coefficients[0][i];
                score += contrib;

                // Lưu lại đóng góp để giải thích (Reason)
                String word = reverseVocabulary.get(i);
                if (word != null) {
                    contributions.put(word, contrib);
                }
            }
        }

        // Tính xác suất Sigmoid
        double prob = 1.0 / (1.0 + Math.exp(-score));

        // Làm tròn 2 chữ số thập phân
        double finalProb = Math.round(prob * 100.0) / 100.0;
        boolean isToxic = prob > 0.5;

        // Lấy top words có đóng góp dương cao nhất (thúc đẩy về phía Toxic)
        List<String> topWords = contributions.entrySet().stream()
                .filter(e -> e.getValue() > 0.1) // Ngưỡng đóng góp ý nghĩa
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .limit(5)
                .map(Map.Entry::getKey)
                .toList();

        String reason = generateReason(isToxic, topWords);

        return new PredictionResultResponse(isToxic, finalProb, reason, topWords);
    }

    private double[] transform(String text) {
        double[] vector = new double[vocabulary.size()];

        // 1. Tokenize
        List<String> tokens = new ArrayList<>();
        Matcher m = TOKEN_PATTERN.matcher(text.toLowerCase());
        while (m.find()) {
            tokens.add(m.group());
        }

        // 2. Tạo N-grams (1, 3) - Sửa đổi để khớp Python ngram_range=(1,3)
        List<String> features = new ArrayList<>(tokens);
        for (int i = 0; i < tokens.size() - 1; i++) {
            // Bigram
            features.add(tokens.get(i) + " " + tokens.get(i + 1));
            // Trigram
            if (i < tokens.size() - 2) {
                features.add(tokens.get(i) + " " + tokens.get(i + 1) + " " + tokens.get(i + 2));
            }
        }

        // 3. Đếm tần suất (TF)
        Map<Integer, Integer> counts = new HashMap<>();
        for (String f : features) {
            if (vocabulary.containsKey(f)) {
                int idx = vocabulary.get(f);
                counts.put(idx, counts.getOrDefault(idx, 0) + 1);
            }
        }

        // 4. TF * IDF
        for (var entry : counts.entrySet()) {
            vector[entry.getKey()] = entry.getValue() * idf[entry.getKey()];
        }

        // 5. Chuẩn hóa L2 (L2 Normalization)
        double sumSq = 0;
        for (double v : vector) sumSq += v * v;
        double norm = Math.sqrt(sumSq);
        if (norm > 0) {
            for (int i = 0; i < vector.length; i++) {
                vector[i] /= norm;
            }
        }

        return vector;
    }

    private String generateReason(boolean isToxic, List<String> words) {
        if (isToxic) {
            return words.isEmpty() ? "Detected toxic patterns." : "Contains offensive words: " + String.join(", ", words);
        }
        return "Content is clean.";
    }

    private double[] convertList(Object obj) {
        return ((List<Number>) obj).stream().mapToDouble(Number::doubleValue).toArray();
    }

}

