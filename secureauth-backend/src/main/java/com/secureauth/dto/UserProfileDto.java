package com.secureauth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * UserProfileDto - safe user data without sensitive information like password.
 * Used for profile endpoints where we need to return user information.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileDto {

    private Long id;
    private String email;
    private String username;
    private String role;
}
