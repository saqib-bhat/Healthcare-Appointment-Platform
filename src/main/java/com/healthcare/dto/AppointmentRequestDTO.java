package com.healthcare.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class AppointmentRequestDTO {
    @NotNull(
            message = "Doctor is required")
    private Long doctorId;
    @NotNull(
            message = "Patient is required")
    private Long patientId;

    @NotNull(
            message = "Appointment date is required")
    @Future(
            message = "Appointment must be scheduled in the future")
    private LocalDateTime appointmentDateTime;

    public AppointmentRequestDTO() {
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
    }
}