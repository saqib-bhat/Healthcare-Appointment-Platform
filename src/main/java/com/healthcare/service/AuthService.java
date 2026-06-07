package com.healthcare.service;

import com.healthcare.dto.AuthResponseDTO;
import com.healthcare.dto.LoginRequestDTO;

public interface AuthService {

    AuthResponseDTO login(
            LoginRequestDTO requestDTO);
}