package com.healthcare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class MedicalRecordDTO {

    @NotNull(
            message = "Patient is required")
    private Long patientId;
    @NotBlank(
            message = "Diagnosis is required")
    @Size(
            min = 3,
            max = 255,
            message = "Diagnosis must be between 3 and 255 characters")
    private String diagnosis;
    @NotBlank(
            message = "Diagnosis is required")
    @Size(
            min = 3,
            max = 255,
            message = "Diagnosis must be between 3 and 255 characters")
    private String prescription;

    public MedicalRecordDTO() {
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getPrescription() {
        return prescription;
    }

    public void setPrescription(String prescription) {
        this.prescription = prescription;
    }
}