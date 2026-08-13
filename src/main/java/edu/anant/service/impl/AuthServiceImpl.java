package edu.anant.service.impl;

import edu.anant.dto.request.LoginRequest;
import edu.anant.dto.request.RefreshTokenRequest;
import edu.anant.dto.request.RegisterRequest;
import edu.anant.dto.response.JwtResponse;
import edu.anant.entity.RefreshToken;
import edu.anant.entity.Role;
import edu.anant.entity.User;
import edu.anant.enums.RoleName;
import edu.anant.exception.DuplicateResourceException;
import edu.anant.exception.ResourceNotFoundException;
import edu.anant.mapper.UserMapper;
import edu.anant.repository.*;
import edu.anant.security.jwt.JwtService;
import edu.anant.security.model.CustomUserDetails;
import edu.anant.service.AuthService;
import edu.anant.util.AccountNumberGenerator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;

@RequiredArgsConstructor
@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final RefreshTokenRepository refreshTokenRepository;

    private final AccountRepository accountRepository;

    private final BranchRepository branchRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    private final UserMapper userMapper;

    private final AccountNumberGenerator accountNumberGenerator;

    @Override
    @Transactional
    public JwtResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

        if (userRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateResourceException("Phone number already exists");
        }

        Role role = roleRepository.findByName(RoleName.ROLE_CUSTOMER)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer role not found"));

        User user = userMapper.toEntity(request);

        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(role);
        user.setEnabled(true);
        user.setAccountNonLocked(true);

        user = userRepository.save(user);

        CustomUserDetails userDetails = new CustomUserDetails(user);

        String accessToken = jwtService.generateAccessToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);

        RefreshToken token = RefreshToken.builder()
                .token(refreshToken)
                .expiryDate(
                        jwtService.extractExpiration(refreshToken)
                                .toInstant()
                                .atZone(java.time.ZoneId.systemDefault())
                                .toLocalDateTime()
                )
                .user(user)
                .build();

        refreshTokenRepository.save(token);

        return JwtResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .user(userMapper.toResponse(user))
                .build();
    }


    @Override
    @Transactional
    public JwtResponse login(LoginRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        CustomUserDetails userDetails =
                (CustomUserDetails) authentication.getPrincipal();

        User user = userDetails.getUser();

        String accessToken = jwtService.generateAccessToken(userDetails);

        String refreshToken = jwtService.generateRefreshToken(userDetails);

        RefreshToken token = refreshTokenRepository
                .findByUserId(user.getId())
                .orElse(
                        RefreshToken.builder()
                                .user(user)
                                .build()
                );

        token.setToken(refreshToken);

        token.setExpired(false);

        token.setRevoked(false);

        token.setExpiryDate(
                jwtService.extractExpiration(refreshToken)
                        .toInstant()
                        .atZone(java.time.ZoneId.systemDefault())
                        .toLocalDateTime()
        );

        refreshTokenRepository.save(token);

        return JwtResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .user(userMapper.toResponse(user))
                .build();

    }


    @Override
    @Transactional
    public JwtResponse refreshToken(RefreshTokenRequest request) {

        RefreshToken refreshToken = refreshTokenRepository
                .findByToken(request.getRefreshToken())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Invalid refresh token"));

        if (refreshToken.getRevoked()) {
            throw new IllegalArgumentException("Refresh token revoked");
        }

        if (refreshToken.getExpired()) {
            throw new IllegalArgumentException("Refresh token expired");
        }

        if (refreshToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Refresh token expired");
        }

        User user = refreshToken.getUser();

        CustomUserDetails userDetails = new CustomUserDetails(user);

        String accessToken = jwtService.generateAccessToken(userDetails);

        String newRefreshToken = jwtService.generateRefreshToken(userDetails);

        refreshToken.setToken(newRefreshToken);

        refreshToken.setExpiryDate(
                jwtService.extractExpiration(newRefreshToken)
                        .toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDateTime()
        );

        refreshToken.setExpired(false);

        refreshToken.setRevoked(false);

        refreshTokenRepository.save(refreshToken);

        return JwtResponse.builder()
                .accessToken(accessToken)
                .refreshToken(newRefreshToken)
                .user(userMapper.toResponse(user))
                .build();

    }

    @Override
    @Transactional
    public void logout(String refreshTokenValue) {

        RefreshToken refreshToken = refreshTokenRepository
                .findByToken(refreshTokenValue)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Refresh token not found"));

        refreshToken.setExpired(true);

        refreshToken.setRevoked(true);

        refreshTokenRepository.save(refreshToken);

    }
}
