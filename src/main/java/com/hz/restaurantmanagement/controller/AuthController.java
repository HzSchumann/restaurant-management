package com.hz.restaurantmanagement.controller;

import com.hz.restaurantmanagement.dto.*;
import com.hz.restaurantmanagement.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserService service;
    public AuthController(UserService service) { this.service = service; }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO dto) {
        LoginResponseDTO res = service.validateLogin(dto.getLogin(), dto.getPassword());
        if (res == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new LoginResponseDTO("Credenciais inválidas", null, null));
        }
        return ResponseEntity.ok(res);
    }
}
