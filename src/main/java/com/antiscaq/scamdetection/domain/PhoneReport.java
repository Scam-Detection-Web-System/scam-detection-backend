package com.antiscaq.scamdetection.domain;

import com.antiscaq.scamdetection.common.enums.PhoneType;
import com.antiscaq.scamdetection.common.enums.ReportStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "phone_reports")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PhoneReport {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "report_id")
    String reportId;

    @Column(name = "phone_number", nullable = false)
    String phoneNumber;

    @Enumerated(EnumType.STRING)
    PhoneType phoneType;

    String carrier;

    String area;

    @Column(nullable = false)
    String label;

    @Column(name = "contact_method", nullable = false)
    String contactMethod;

    @Column(name = "scam_technique", nullable = false)
    String scamTechnique;

    @Column(nullable = false, columnDefinition = "TEXT")
    String content;

    @Enumerated(EnumType.STRING)
    ReportStatus status;

    @CreationTimestamp
    @Column(updatable = false)
    LocalDateTime createdAt;

    @UpdateTimestamp
    LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    User user;

    @OneToOne(mappedBy = "phoneReport", cascade = CascadeType.ALL)
    PredictionResult predictionResult;


}
