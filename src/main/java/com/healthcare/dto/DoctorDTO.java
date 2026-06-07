package com.healthcare.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class DoctorDTO {
    @NotBlank(
            message = "Full name is required")
    private String fullName;
    @Email(
            message = "Invalid email")
    @NotBlank(
            message = "Email is required")
    private String email;
    @NotBlank(
            message = "Specialization is required")
    @Size(
            min = 3,
            max = 50,
            message = "Specialization must be between 3 and 50 characters")
    private String specialization;
    @Pattern(
            regexp = "^[0-9]{10}$",
            message =
                    "Phone number must be 10 digits")
    private String phoneNumber;

    public DoctorDTO() {
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}