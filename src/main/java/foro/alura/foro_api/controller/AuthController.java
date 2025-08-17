package foro.alura.foro_api.controller;

import foro.alura.foro_api.dto.AuthRequest;
import foro.alura.foro_api.dto.AuthResponse;
import foro.alura.foro_api.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping
    public AuthResponse login(@RequestBody AuthRequest request) {
        return authService.authenticate(request);
    }
}
