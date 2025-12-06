package com.abctelecom.billing.service;

import com.abctelecom.billing.dto.LoginRequest;
import com.abctelecom.billing.dto.LoginResponse;
import com.abctelecom.billing.entity.User;
import com.abctelecom.billing.exception.ApplicationException;
import com.abctelecom.billing.repository.UserRepository;
import com.abctelecom.billing.security.JwtTokenProvider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for AuthService.
 */
@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtTokenProvider jwtTokenProvider;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    private User testUser;

    @BeforeEach
    public void setUp() {
        testUser = User.builder()
            .id(1L)
            .username("testuser")
            .email("test@example.com")
            .password("encodedPassword")
            .firstName("Test")
            .lastName("User")
            .role(User.UserRole.CUSTOMER)
            .active(true)
            .createdAt(LocalDateTime.now())
            .updatedAt(LocalDateTime.now())
            .build();
    }

    @Test
    public void testLoginSuccess() {
        LoginRequest request = new LoginRequest("testuser", "password");

        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testuser");
        when(authenticationManager.authenticate(any())).thenReturn(authentication);
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));
        when(jwtTokenProvider.generateToken("testuser")).thenReturn("test-token");
        when(jwtTokenProvider.generateRefreshToken("testuser")).thenReturn("test-refresh-token");

        LoginResponse response = authService.login(request);

        assertNotNull(response);
        assertEquals("testuser", response.getUsername());
        assertEquals("test-token", response.getToken());
        assertEquals("test-refresh-token", response.getRefreshToken());

        verify(authenticationManager, times(1)).authenticate(any());
        verify(userRepository, times(1)).findByUsername("testuser");
    }

    @Test
    public void testLoginInvalidCredentials() {
        LoginRequest request = new LoginRequest("testuser", "wrongpassword");

        when(authenticationManager.authenticate(any()))
            .thenThrow(new org.springframework.security.core.AuthenticationException("Invalid credentials") {});

        assertThrows(ApplicationException.class, () -> authService.login(request));
        verify(authenticationManager, times(1)).authenticate(any());
    }

    @Test
    public void testValidateTokenSuccess() {
        when(jwtTokenProvider.validateToken("valid-token")).thenReturn(true);

        boolean result = authService.validateToken("valid-token");

        assertTrue(result);
        verify(jwtTokenProvider, times(1)).validateToken("valid-token");
    }

    @Test
    public void testValidateTokenFailure() {
        when(jwtTokenProvider.validateToken("invalid-token")).thenReturn(false);

        boolean result = authService.validateToken("invalid-token");

        assertFalse(result);
        verify(jwtTokenProvider, times(1)).validateToken("invalid-token");
    }
}
