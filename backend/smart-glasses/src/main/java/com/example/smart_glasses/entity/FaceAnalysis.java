package com.example.smart_glasses.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.DecimalMax;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "FACE_ANALYSIS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FaceAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "analysis_id")
    private Integer analysisId;

    @JsonProperty("sessionsId")
    @NotBlank(message = "Sessions ID must not be blank")
    @Column(name = "sessions_id", nullable = false, length = 100)
    private String sessionsId;

    @Column(name = "detected_shape_id")
    private Integer detectedShapeId;

    @Column(name = "scan_date")
    private LocalDateTime scanDate;

    @DecimalMin(value = "0.0", message = "Confidence score must be at least 0")
    @DecimalMax(value = "100.0", message = "Confidence score must be at most 100")
    @Column(name = "confidence_score", precision = 5, scale = 2)
    private BigDecimal confidenceScore;
}