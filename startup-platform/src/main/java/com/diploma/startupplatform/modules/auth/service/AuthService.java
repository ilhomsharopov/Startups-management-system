package com.diploma.startupplatform.modules.auth.service;

import com.diploma.startupplatform.common.exception.BusinessException;
import com.diploma.startupplatform.modules.auth.dto.AuthResponse;
import com.diploma.startupplatform.modules.auth.dto.LoginRequest;
import com.diploma.startupplatform.modules.auth.dto.RefreshTokenRequest;
import com.diploma.startupplatform.modules.auth.dto.RegisterRequest;
import com.diploma.startupplatform.modules.user.entity.User;
import com.diploma.startupplatform.modules.user.repository.UserRepository;
import com.diploma.startupplatform.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Value("${app.jwt.access-token-expiration-ms:3600000}")
    private long accessTokenExpirationMs;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw BusinessException.conflict("Bu email bilan foydalanuvchi allaqachon mavjud");
        }
        if (userRepository.existsByUsername(request.getUsername())) {
            throw BusinessException.conflict("Bu username band");
        }

        User user = User.builder()
                .email(request.getEmail().toLowerCase().trim())
                .username(request.getUsername().toLowerCase().trim())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .roles(request.getRoles())
                .emailVerified(false)
                .verified(false)
                .enabled(true)
                .preferredLanguage("uz")
                .build();

        User saved = userRepository.save(user);
        log.info("New user registered: {} with roles {}", saved.getEmail(), saved.getRoles());

        return buildAuthResponse(saved);
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmailOrUsername(
                        request.getIdentifier().toLowerCase().trim(),
                        request.getIdentifier().toLowerCase().trim()
                )
                .orElseThrow(() -> BusinessException.unauthorized("Email yoki parol noto'g'ri"));

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUsername(), request.getPassword())
            );
        } catch (BadCredentialsException e) {
            throw BusinessException.unauthorized("Email yoki parol noto'g'ri");
        }

        log.info("User logged in: {}", user.getEmail());
        return buildAuthResponse(user);
    }

    public AuthResponse refreshToken(RefreshTokenRequest request) {
        String refreshToken = request.getRefreshToken();

        try {
            if (jwtService.isTokenExpired(refreshToken)) {
                throw BusinessException.unauthorized("Refresh token muddati tugagan");
            }

            String username = jwtService.extractUsername(refreshToken);
            User user = userRepository.findByUsername(username)
                    .orElseThrow(() -> BusinessException.unauthorized("Foydalanuvchi topilmadi"));

            return buildAuthResponse(user);
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            throw BusinessException.unauthorized("Yaroqsiz refresh token");
        }
    }

    private AuthResponse buildAuthResponse(User user) {
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .expiresIn(accessTokenExpirationMs / 1000)
                .user(AuthResponse.UserInfo.builder()
                        .id(user.getId())
                        .email(user.getEmail())
                        .username(user.getUsername())
                        .fullName(user.getFullName())
                        .avatarUrl(user.getAvatarUrl())
                        .roles(user.getRoles())
                        .emailVerified(user.getEmailVerified())
                        .verified(user.getVerified())
                        .build())
                .build();
    }
}
