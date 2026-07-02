package com.example.miniprojectss13.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AuthResponse {

    private String tokenType;
    private String accessToken;
    private UserResponse user;
}
