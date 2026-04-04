package com.antiscaq.scamdetection.domain;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table(name = "prediction_results")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PredictionResult {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "result_id")
    String resultId;

    boolean isToxic;
    double score;
    String reason;
    List<String> words;

    @OneToOne
    @JoinColumn(name = "report_id", nullable = false)
    PhoneReport phoneReport;


}
