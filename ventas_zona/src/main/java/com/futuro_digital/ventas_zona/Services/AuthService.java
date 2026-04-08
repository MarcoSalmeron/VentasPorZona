package com.futuro_digital.ventas_zona.Services;

import com.futuro_digital.ventas_zona.DTOs.Requests.LoginRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.AuthResponse;

public interface AuthService {

    AuthResponse getLogin(LoginRequest request);

    AuthResponse getUserRegister(LoginRequest request);

    AuthResponse getAdminRegister(LoginRequest request);
}
