package edu.anant.service;

import edu.anant.dto.request.LoginRequest;
import edu.anant.dto.request.RefreshTokenRequest;
import edu.anant.dto.request.RegisterRequest;
import edu.anant.dto.response.JwtResponse;

public interface AuthService {

    JwtResponse register(RegisterRequest request);

    JwtResponse login(LoginRequest request);

    JwtResponse refreshToken(RefreshTokenRequest request);

    void logout(String refreshToken);

}