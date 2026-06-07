package com.healthcare.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class AuthResponseDTO {
    @NotBlank(
            message = "Message cannot be empty")
    private String message;
    @NotBlank(
            message = "Role cannot be empty")
    private String role;

    @Email(
            message = "Invalid email")
    @NotBlank(
            message = "Email is required")
    private String email;





    public AuthResponseDTO(
            String message,
            String role,
            String email ){

        this.message = message;
        this.role = role;
        this.email = email;

    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}