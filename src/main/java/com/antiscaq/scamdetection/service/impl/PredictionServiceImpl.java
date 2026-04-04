package com.antiscaq.scamdetection.service.impl;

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

    private static final Pattern TOKEN_PATTERN = Pattern.compile("\\b[\\p{L}0-9_]{2,}\\b",
            Pattern.UNICODE_CHARACTER_CLASS);

    @Override
    @PostConstruct
    public void init() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = getClass().getClassLoader().getResourceAsStream("train_data/model.json");
        Map<String, Object> data = mapper.readValue(is, Map.class);

        vocabulary = (Map<String, Integer>) data.get("vocabulary");
        idf = convertList(data.get("idf"));
        intercept = convertList(data.get("intercept"));
        classes = (List<Integer>) data.get("classes");

        List<List<Number>> coefList = (List<List<Number>>) data.get("coefficients");
        coefficients = new double[coefList.size()][coefList.get(0).size()];
        for (int i = 0; i < coefList.size(); i++) {
            for (int j = 0; j < coefList.get(i).size(); j++) {
                coefficients[i][j] = coefList.get(i).get(j).doubleValue();
            }
        }
        System.out.println("Model Ready. Classes order: " + classes);
    }


        @Override
        public PredictionResultResponse predict(String text) {
            double[] tfidfVector = transform(text);

            double score = intercept[0];
            Map<String, Double> contributions = new HashMap<>();

            // tính contribution từng từ
            for (Map.Entry<String, Integer> entry : vocabulary.entrySet()) {
                int idx = entry.getValue();
                double contrib = tfidfVector[idx] * coefficients[0][idx];

                if (contrib > 0) {
                    contributions.put(entry.getKey(), contrib);
                }

                score += contrib;
            }

            // sigmoid -> probability
            double prob = 1.0 / (1.0 + Math.exp(-score));
            prob = Math.round(prob * 100.0) / 100.0;

            boolean isToxic = prob > 0.5;

            // lấy top words
            List<String> topWords = contributions.entrySet().stream()
                    .filter(e -> e.getValue() > 0.2)
                    .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                    .limit(5)
                    .map(Map.Entry::getKey)
                    .toList();

            String reason = generateReason(isToxic, topWords);

            return new PredictionResultResponse(isToxic, prob, reason, topWords);
        }

        // ================= TF-IDF =================
        private double[] transform(String text) {
            double[] vector = new double[vocabulary.size()];
            if (text == null) return vector;

            List<String> tokens = new ArrayList<>();
            Matcher m = TOKEN_PATTERN.matcher(text.toLowerCase());

            while (m.find()) {
                tokens.add(m.group());
            }

            // unigram + bigram
            List<String> features = new ArrayList<>(tokens);
            for (int i = 0; i < tokens.size() - 1; i++) {
                features.add(tokens.get(i) + " " + tokens.get(i + 1));
            }

            Map<Integer, Integer> counts = new HashMap<>();

            for (String f : features) {
                if (vocabulary.containsKey(f)) {
                    int idx = vocabulary.get(f);
                    counts.put(idx, counts.getOrDefault(idx, 0) + 1);
                }
            }

            // TF * IDF
            for (var entry : counts.entrySet()) {
                vector[entry.getKey()] = entry.getValue() * idf[entry.getKey()];
            }

            // normalize (L2)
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

        // ================= REASON =================
        private String generateReason(boolean isToxic, List<String> words) {
            if (isToxic) {
                if (!words.isEmpty()) {
                    return "Contains abusive language: " + String.join(", ", words);
                }
                return "Detected toxic or offensive content";
            } else {
                return "Content appears safe and non-toxic";
            }
        }

        private double[] convertList(Object obj) {
            return ((List<Number>) obj)
                    .stream()
                    .mapToDouble(Number::doubleValue)
                    .toArray();
        }
    }

