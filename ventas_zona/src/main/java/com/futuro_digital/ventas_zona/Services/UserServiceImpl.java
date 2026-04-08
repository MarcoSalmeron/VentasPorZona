package com.futuro_digital.ventas_zona.Services;

import com.futuro_digital.ventas_zona.DTOs.Response.UserResponse;
import com.futuro_digital.ventas_zona.Mapper.ResponseMapper;
import com.futuro_digital.ventas_zona.Models.User;
import com.futuro_digital.ventas_zona.Repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public UserResponse findUser(Long idUser) {
        User user = userRepository
                .findById(idUser)
                .orElseThrow(()->new EntityNotFoundException("Usuario con ID: "+idUser+" no encontrado!"));

        return ResponseMapper.toResponse(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> userList() {
        return ResponseMapper.userResponseList(userRepository.findAll());
    }
}
