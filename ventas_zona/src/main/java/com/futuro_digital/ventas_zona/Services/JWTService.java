package com.futuro_digital.ventas_zona.Services;

import com.futuro_digital.ventas_zona.Models.User;
import io.jsonwebtoken.Claims;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.function.Function;

public interface JWTService {

    String getToken(User user);

    <T> T getClaim(String token, Function<Claims,T> claimsResolver);

    boolean isTokenExpired(String token);

    String getUserFromToken(String token);

    boolean isTokenValid(String token, UserDetails userDetails);
}
