package peaksoft.finalprojectinstagram.api;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import peaksoft.finalprojectinstagram.dto.auth.*;
import peaksoft.finalprojectinstagram.service.AuthService;

@RestController
@RequestMapping("/api/auth") // URL башталышы
@RequiredArgsConstructor
public class AuthApi {

    private final AuthService authService;

    // Регистрация үчүн API
    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    // Login (Кирүү) үчүн API
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}