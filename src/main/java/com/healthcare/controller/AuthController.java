package com.healthcare.controller;

import com.healthcare.dto.AuthResponseDTO;
import com.healthcare.dto.LoginRequestDTO;
import com.healthcare.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(
            AuthService authService) {

        this.authService = authService;
    }

    @PostMapping("/login")
    public AuthResponseDTO login(
            @RequestBody
            LoginRequestDTO requestDTO) {

        return authService.login(
                requestDTO);
    }
}