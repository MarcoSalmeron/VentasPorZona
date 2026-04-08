package com.futuro_digital.ventas_zona.Controllers.Admin;

import com.futuro_digital.ventas_zona.DTOs.Response.UserResponse;
import com.futuro_digital.ventas_zona.Services.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/v1/user")
public class UserController {

    private final UserService userService;

    @GetMapping("/all")
    public ResponseEntity<List<UserResponse>> all(){
        log.info("Endpoint ejecutado: /api/v1/user/all");
        return ResponseEntity.ok(userService.userList());
    }

    @GetMapping("/find/{idUsuario}")
    public ResponseEntity<UserResponse> find(@PathVariable Long idUsuario){
        log.info("Endpoint ejecutado: /api/v1/user/find/"+idUsuario);
        return ResponseEntity.ok(userService.findUser(idUsuario));
    }
}
