package com.example.securityjwt.dto;

public class AuthResponse {

    public String token;

    public AuthResponse(String token) {
        this.token = token;
    }
}