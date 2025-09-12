package com.example.backend.mapper;

import com.example.backend.dto.AuthenticationDto;

public class AuthenticationMapper {

    public static AuthenticationDto toDto(String token) {
        AuthenticationDto jwt=new AuthenticationDto(token);
        return jwt;
    }
}