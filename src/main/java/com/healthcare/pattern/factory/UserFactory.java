package com.healthcare.pattern.factory;

import com.healthcare.entity.User;

public class UserFactory {

    private UserFactory() {
    }

    public static User createPatientUser(
            String fullName,
            String email,
            String password) {

        return new User.UserBuilder()
                .fullName(fullName)
                .email(email)
                .password(password)
                .role("PATIENT")
                .build();
    }

    public static User createDoctorUser(
            String fullName,
            String email,
            String password) {

        return new User.UserBuilder()
                .fullName(fullName)
                .email(email)
                .password(password)
                .role("DOCTOR")
                .build();
    }

    public static User createAdminUser(
            String fullName,
            String email,
            String password) {

        return new User.UserBuilder()
                .fullName(fullName)
                .email(email)
                .password(password)
                .role("ADMIN")
                .build();
    }
}