package com.abctelecom.billing.service;

import com.abctelecom.billing.dto.UpdateUserRequest;
import com.abctelecom.billing.dto.UserResponse;
import com.abctelecom.billing.entity.User;
import com.abctelecom.billing.exception.ApplicationException;
import com.abctelecom.billing.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for user management operations.
 */
@Slf4j
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    /**
     * Get user by id.
     */
    public UserResponse getUserById(Long id) {
        log.info("Fetching user with id: {}", id);
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ApplicationException("User not found", "USER_NOT_FOUND", 404));
        return convertToResponse(user);
    }

    /**
     * Get user by username.
     */
    public UserResponse getUserByUsername(String username) {
        log.info("Fetching user with username: {}", username);
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new ApplicationException("User not found", "USER_NOT_FOUND", 404));
        return convertToResponse(user);
    }

    /**
     * Get all users.
     */
    public List<UserResponse> getAllUsers() {
        log.info("Fetching all users");
        return userRepository.findAll().stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }

    /**
     * Update user.
     */
    @Transactional
    public UserResponse updateUser(Long id, UpdateUserRequest request) {
        log.info("Updating user with id: {}", id);
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ApplicationException("User not found", "USER_NOT_FOUND", 404));

        if (request.getFirstName() != null) {
            user.setFirstName(request.getFirstName());
        }
        if (request.getLastName() != null) {
            user.setLastName(request.getLastName());
        }
        if (request.getPhoneNumber() != null) {
            user.setPhoneNumber(request.getPhoneNumber());
        }
        if (request.getEmail() != null && !request.getEmail().equals(user.getEmail())) {
            if (userRepository.existsByEmail(request.getEmail())) {
                throw new ApplicationException("Email already exists", "EMAIL_EXISTS", 409);
            }
            user.setEmail(request.getEmail());
        }

        user = userRepository.save(user);
        log.info("User updated successfully: {}", id);
        return convertToResponse(user);
    }

    /**
     * Delete user.
     */
    @Transactional
    public void deleteUser(Long id) {
        log.info("Deleting user with id: {}", id);
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ApplicationException("User not found", "USER_NOT_FOUND", 404));
        user.setActive(false);
        userRepository.save(user);
        log.info("User deleted successfully: {}", id);
    }

    /**
     * Convert User entity to UserResponse DTO.
     */
    private UserResponse convertToResponse(User user) {
        return UserResponse.builder()
            .id(user.getId())
            .username(user.getUsername())
            .email(user.getEmail())
            .firstName(user.getFirstName())
            .lastName(user.getLastName())
            .phoneNumber(user.getPhoneNumber())
            .role(user.getRole().name())
            .active(user.getActive())
            .createdAt(user.getCreatedAt().toString())
            .updatedAt(user.getUpdatedAt().toString())
            .build();
    }
}
