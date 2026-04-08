package com.futuro_digital.ventas_zona.DTOs.Response;

public record UserResponse(
        Long idUsuario,
        String username,
        String password,
        String role
) { }
