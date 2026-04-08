package com.futuro_digital.ventas_zona.Services;

import com.futuro_digital.ventas_zona.DTOs.Response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse findUser(Long idUser);

    List<UserResponse> userList();
}
