package com.secureauth.controller;

import com.secureauth.dto.UserProfileDto;
import com.secureauth.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * UserController handles protected endpoints that require authentication.
 * Example: GET /api/users/profile - Get current user profile
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    /**
     * Get current authenticated user's profile
     */
    @GetMapping("/profile")
    public ResponseEntity<UserProfileDto> getProfile(Authentication authentication) {
        User user = (User) authentication.getPrincipal();

        UserProfileDto profile = new UserProfileDto();
        profile.setId(user.getId());
        profile.setUsername(user.getUsername());
        profile.setEmail(user.getEmail());
        profile.setRole(user.getRole().name());

        return ResponseEntity.ok(profile);
    }
}
