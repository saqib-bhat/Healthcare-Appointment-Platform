package com.healthcare.service.impl;

import com.healthcare.dto.AuthResponseDTO;
import com.healthcare.dto.LoginRequestDTO;
import com.healthcare.entity.User;
import com.healthcare.exception.ResourceNotFoundException;
import com.healthcare.repository.UserRepository;
import com.healthcare.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl
        implements AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;


    public AuthServiceImpl(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public AuthResponseDTO login(
            LoginRequestDTO requestDTO) {

        User user =
                userRepository.findByEmail(
                                requestDTO.getEmail())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "User not found"));


        boolean validPassword =
                passwordEncoder.matches(
                        requestDTO.getPassword(),
                        user.getPassword());

        if (!validPassword) {

            throw new RuntimeException(
                    "Invalid password");
        }



        return new AuthResponseDTO(
                "Login Successful",
                user.getRole(),
                user.getEmail());
    }
}