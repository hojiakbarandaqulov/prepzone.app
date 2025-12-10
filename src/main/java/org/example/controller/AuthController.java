package org.example.controller;


import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dto.ApiResponse;
import org.example.dto.auth.LoginDTO;
import org.example.dto.auth.RegistrationDTO;
import org.example.dto.auth.ResetPasswordDTO;
import org.example.dto.auth.UpdatePasswordDTO;
import org.example.service.AuthService;
import org.example.service.impl.AuthServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping(value = "registration")
    public ApiResponse<?> registration(@Valid @RequestBody RegistrationDTO dto) {
         return authService.registration(dto);
    }

    @PostMapping(value = "login")
    public ApiResponse<?> login(@Valid @RequestBody LoginDTO dto) {
        return authService.login(dto);
    }

    @PermitAll
    @GetMapping(value = "verification/{token}")
    public ApiResponse<String> verification(@PathVariable("token") String token) {
        return authService.verification(token);
    }

    @PostMapping("registration/reset")
    public ApiResponse<String> resent(@Valid @RequestBody ResetPasswordDTO dto) {
        return authService.resetPassword(dto);
    }

    @PostMapping("registration/reset-password/confirm")
    public ApiResponse<?> resentPassword(@Valid @RequestBody UpdatePasswordDTO dto) {
       return authService.updatePassword(dto);
    }
}

