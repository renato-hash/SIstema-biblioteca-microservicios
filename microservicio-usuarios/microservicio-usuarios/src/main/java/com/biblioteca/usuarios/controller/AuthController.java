package com.biblioteca.usuarios.controller;

import com.biblioteca.usuarios.service.JwtService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtService jwtService;

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        return jwtService.generateToken(request.getUsername());
    }

    @GetMapping("/test")
    public String test() {
        return "AUTH FUNCIONA";
    }
}

@Data
class LoginRequest {
    private String username;
    private String password;
}