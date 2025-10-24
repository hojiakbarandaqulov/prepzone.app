package org.example.service;

import org.example.dto.ApiResponse;
import org.example.dto.auth.LoginDTO;
import org.example.dto.auth.RegistrationDTO;
import org.example.dto.auth.ResetPasswordDTO;
import org.example.dto.auth.UpdatePasswordDTO;
import org.springframework.stereotype.Service;

public interface AuthService {

    ApiResponse<?> registration(RegistrationDTO dto);

    ApiResponse<?> login(LoginDTO dto);

    ApiResponse<String> verification(String token);

    ApiResponse<String> resetPassword(ResetPasswordDTO dto);

    ApiResponse<?> updatePassword(UpdatePasswordDTO dto);
}
