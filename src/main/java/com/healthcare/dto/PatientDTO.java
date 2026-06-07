package com.healthcare.dto;

import jakarta.validation.constraints.*;

public class PatientDTO {
    @NotBlank(
            message = "Full name is required")
    private String fullName;

    @Email(
            message = "Invalid email")
    @NotBlank(
            message = "Email is required")
    private String email;

    @Min(
            value = 1,
            message = "Age must be greater than 0")
    @Max(
            value = 120,
            message = "Age cannot exceed 120")
    private int age;

    @NotBlank(
            message = "Gender is required")
    private String gender;

    @Pattern(
            regexp = "^[0-9]{10}$",
            message =
                    "Phone number must be 10 digits")
    private String phoneNumber;
    public PatientDTO() {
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

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}