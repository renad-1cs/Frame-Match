package com.example.smart_glasses.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.DecimalMax;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "FACE_ANALYSIS")
public class FaceAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "analysis_id")
    private Integer analysisId;

    @NotBlank(message = "Sessions ID must not be blank")
    @Column(name = "sessions_id", nullable = false, length = 100)
    private String sessionsId;

    @Column(name = "detected_shape_id")
    private Integer detectedShapeId;

    @Column(name = "scan_date")
    private LocalDateTime scanDate;

    @DecimalMin(value = "0.0",
            message = "Confidence score must be at least 0")
    @DecimalMax(value = "100.0",
            message = "Confidence score must be at most 100")
    @Column(name = "confidence_score", precision = 5, scale = 2)
    private BigDecimal confidenceScore;

    public FaceAnalysis() {
    }

    public Integer getAnalysisId() {
        return analysisId;
    }

    public void setAnalysisId(Integer analysisId) {
        this.analysisId = analysisId;
    }

    public String getSessionsId() {
        return sessionsId;
    }

    public void setSessionsId(String sessionsId) {
        this.sessionsId = sessionsId;
    }

    public Integer getDetectedShapeId() {
        return detectedShapeId;
    }

    public void setDetectedShapeId(Integer detectedShapeId) {
        this.detectedShapeId = detectedShapeId;
    }

    public LocalDateTime getScanDate() {
        return scanDate;
    }

    public void setScanDate(LocalDateTime scanDate) {
        this.scanDate = scanDate;
    }

    public BigDecimal getConfidenceScore() {
        return confidenceScore;
    }

    public void setConfidenceScore(BigDecimal confidenceScore) {
        this.confidenceScore = confidenceScore;
    }
}