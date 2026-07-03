package com.orderflowspringmvc.auth.service;

import com.orderflowspringmvc.auth.dto.*;
import com.orderflowspringmvc.auth.model.Role;
import com.orderflowspringmvc.auth.model.User;
import com.orderflowspringmvc.auth.repository.InMemoryUserRepository;
import com.orderflowspringmvc.common.exception.BusinessException;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private static final long TOKEN_EXPIRATION_SECONDS = 60;

    private final InMemoryUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final Map<String, Session> sessions = new ConcurrentHashMap<>();

    public AuthService(InMemoryUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse register(RegisterRequest request) {
        validateRegisterRequest(request);

        String email = request.email().trim().toLowerCase();
        userRepository.findByEmail(email).ifPresent(user -> {
            throw new BusinessException("E-mail already registered");
        });

        Role role = request.role() == null ? Role.CUSTOMER : request.role();
        User user = new User(
                UUID.randomUUID(),
                request.name().trim(),
                email,
                passwordEncoder.encode(request.password()),
                role,
                LocalDateTime.now()
        );

        return UserResponse.from(userRepository.save(user));
    }

    public AuthResponse login(LoginRequest request) {
        if (request == null || isBlank(request.email()) || isBlank(request.password())) {
            throw new BusinessException("Email and password are required");
        }

        User user = userRepository.findByEmail(request.email().trim().toLowerCase())
                .orElseThrow(() -> new BusinessException("Invalid credentials"));

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new BusinessException("Invalid credentials");
        }

        String token = "dev-token-" + UUID.randomUUID();
        sessions.put(token, new Session(user.getId(), LocalDateTime.now().plusSeconds(TOKEN_EXPIRATION_SECONDS)));
        return new AuthResponse(token, "Bearer", TOKEN_EXPIRATION_SECONDS);
    }

    public UserResponse me(String authorization) {
        String token = extractToken(authorization);
        Session session = sessions.get(token);
        if (session == null || session.expiresAt().isBefore(LocalDateTime.now())) {
            throw new BusinessException("Invalid or expired token");
        }

        User user = userRepository.findById(session.userId())
                .orElseThrow(() -> new BusinessException("Invalid or expired token"));
        return UserResponse.from(user);
    }

    private void validateRegisterRequest(RegisterRequest request) {
        if (request == null) {
            throw new BusinessException("Request body is required");
        }
        if (isBlank(request.name())) {
            throw new BusinessException("Name is required");
        }
        if (isBlank(request.email()) || !request.email().contains("@")) {
            throw new BusinessException("A valid email is required");
        }
        if (isBlank(request.password()) || request.password().length() < 6) {
            throw new BusinessException("Password must have at least 6 characters");
        }
    }

    private String extractToken(String authorization) {
        if (isBlank(authorization) || !authorization.startsWith("Bearer ")) {
            throw new BusinessException("Authorization header must use Bearer token");
        }
        return authorization.substring("Bearer ".length()).trim();
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
