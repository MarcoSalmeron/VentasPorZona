package com.futuro_digital.ventas_zona.Controllers;

import com.futuro_digital.ventas_zona.DTOs.Requests.LoginRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.AuthResponse;
import com.futuro_digital.ventas_zona.Services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/auth/api/v3")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register/user")
    public ResponseEntity<AuthResponse> userRegister(@RequestBody @Valid LoginRequest request){
        log.info("Endpoint ejecutado: /auth/api/v3/register/user");
        return ResponseEntity.ok(authService.getUserRegister(request));
    }

    @PostMapping("/register/admin")
    public ResponseEntity<AuthResponse> adminRegister(@RequestBody @Valid LoginRequest request){
        log.info("Endpoint ejecutado: /auth/api/v3/register/admin");
        return ResponseEntity.ok(authService.getAdminRegister(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid LoginRequest request){
        log.info("Endpoint ejecutado: /auth/api/v3/login");
        return ResponseEntity.ok(authService.getLogin(request));
    }
}
