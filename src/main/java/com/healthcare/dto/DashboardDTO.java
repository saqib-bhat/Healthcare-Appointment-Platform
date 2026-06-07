package com.healthcare.dto;

public class DashboardDTO {

    private Long totalDoctors;

    private Long totalPatients;

    private Long totalAppointments;

    private Long bookedAppointments;

    private Long cancelledAppointments;

    private Long totalMedicalRecords;

    public DashboardDTO() {
    }

    public Long getTotalDoctors() {
        return totalDoctors;
    }

    public void setTotalDoctors(Long totalDoctors) {
        this.totalDoctors = totalDoctors;
    }

    public Long getTotalPatients() {
        return totalPatients;
    }

    public void setTotalPatients(Long totalPatients) {
        this.totalPatients = totalPatients;
    }

    public Long getTotalAppointments() {
        return totalAppointments;
    }

    public void setTotalAppointments(Long totalAppointments) {
        this.totalAppointments = totalAppointments;
    }

    public Long getBookedAppointments() {
        return bookedAppointments;
    }

    public void setBookedAppointments(Long bookedAppointments) {
        this.bookedAppointments = bookedAppointments;
    }

    public Long getCancelledAppointments() {
        return cancelledAppointments;
    }

    public void setCancelledAppointments(Long cancelledAppointments) {
        this.cancelledAppointments = cancelledAppointments;
    }

    public Long getTotalMedicalRecords() {
        return totalMedicalRecords;
    }

    public void setTotalMedicalRecords(Long totalMedicalRecords) {
        this.totalMedicalRecords = totalMedicalRecords;
    }
}