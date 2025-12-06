package com.abctelecom.billing.service;

import com.abctelecom.billing.dto.LoginRequest;
import com.abctelecom.billing.dto.LoginResponse;
import com.abctelecom.billing.dto.RegisterRequest;
import com.abctelecom.billing.entity.User;
import com.abctelecom.billing.exception.ApplicationException;
import com.abctelecom.billing.repository.UserRepository;
import com.abctelecom.billing.security.JwtTokenProvider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Service for authentication operations.
 */
@Slf4j
@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Register a new user.
     */
    @Transactional
    public LoginResponse register(RegisterRequest request) {
        log.info("Registering new user: {}", request.getUsername());

        // Validate input
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new ApplicationException("Passwords do not match", "PASSWORD_MISMATCH", 400);
        }

        // Check if username already exists
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ApplicationException("Username already exists", "USERNAME_EXISTS", 409);
        }

        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ApplicationException("Email already exists", "EMAIL_EXISTS", 409);
        }

        // Create new user
        User user = User.builder()
            .username(request.getUsername())
            .email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword()))
            .firstName(request.getFirstName())
            .lastName(request.getLastName())
            .phoneNumber(request.getPhoneNumber())
            .role(User.UserRole.CUSTOMER)
            .active(true)
            .build();

        user = userRepository.save(user);
        log.info("User registered successfully: {}", user.getId());

        // Generate tokens
        String token = jwtTokenProvider.generateToken(user.getUsername());
        String refreshToken = jwtTokenProvider.generateRefreshToken(user.getUsername());

        return LoginResponse.builder()
            .token(token)
            .refreshToken(refreshToken)
            .userId(user.getId())
            .username(user.getUsername())
            .email(user.getEmail())
            .role(user.getRole().name())
            .message("User registered successfully")
            .build();
    }

    /**
     * Authenticate user and return JWT token.
     */
    @Transactional
    public LoginResponse login(LoginRequest request) {
        log.info("User login attempt: {}", request.getUsername());

        try {
            // Authenticate user
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    request.getUsername(),
                    request.getPassword()
                )
            );

            // Update last login time
            User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ApplicationException("User not found", "USER_NOT_FOUND", 404));
            
            user.setLastLogin(LocalDateTime.now());
            userRepository.save(user);

            // Generate tokens
            String token = jwtTokenProvider.generateToken(authentication.getName());
            String refreshToken = jwtTokenProvider.generateRefreshToken(authentication.getName());

            log.info("User logged in successfully: {}", request.getUsername());

            return LoginResponse.builder()
                .token(token)
                .refreshToken(refreshToken)
                .userId(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().name())
                .message("Login successful")
                .build();

        } catch (AuthenticationException ex) {
            log.error("Authentication failed for user: {}", request.getUsername());
            throw new ApplicationException("Invalid username or password", "INVALID_CREDENTIALS", 401);
        }
    }

    /**
     * Validate JWT token.
     */
    public boolean validateToken(String token) {
        return jwtTokenProvider.validateToken(token);
    }

    /**
     * Get username from token.
     */
    public String getUsernameFromToken(String token) {
        return jwtTokenProvider.getUsernameFromToken(token);
    }
}
