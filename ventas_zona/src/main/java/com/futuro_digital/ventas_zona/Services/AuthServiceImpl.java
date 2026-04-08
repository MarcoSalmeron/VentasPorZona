package com.futuro_digital.ventas_zona.Services;

import com.futuro_digital.ventas_zona.DTOs.Requests.LoginRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.AuthResponse;
import com.futuro_digital.ventas_zona.Models.Role;
import com.futuro_digital.ventas_zona.Models.User;
import com.futuro_digital.ventas_zona.Repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    private final AuthenticationManager authenticationManager;

    private final PasswordEncoder passwordEncoder;

    private final JWTService jwtService;

    @Override
    @Transactional(readOnly = true)
    public AuthResponse getLogin(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.username().toUpperCase().trim(), request.password().trim()));
        User user = userRepository
                .findByUsername(request.username().toUpperCase().trim())
                .orElseThrow(()->new EntityNotFoundException("Usuario con Username: "+request.username()+" no encontrado!"));

        return new AuthResponse(jwtService.getToken(user));
    }

    @Override
    @Transactional
    public AuthResponse getUserRegister(LoginRequest request) {
        User user = User.builder()
                .username(request.username().toUpperCase().trim())
                .password(passwordEncoder.encode(request.password().trim()))
                .role(Role.USER)
                .build();

        return new AuthResponse(jwtService.getToken(userRepository.save(user)));
    }

    @Override
    @Transactional
    public AuthResponse getAdminRegister(LoginRequest request) {
        User user = User.builder()
                .username(request.username().toUpperCase().trim())
                .password(passwordEncoder.encode(request.password().trim()))
                .role(Role.ADMIN)
                .build();

        return new AuthResponse(jwtService.getToken(userRepository.save(user)));
    }

}
