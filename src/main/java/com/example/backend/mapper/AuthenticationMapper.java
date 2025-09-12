package com.example.backend.mapper;

import com.example.backend.dto.AuthenticationDto;
import com.example.backend.model.User;

public class AuthenticationMapper {

    public static AuthenticationDto toDto(User user, String token) {
        AuthenticationDto dto=new AuthenticationDto(user.getId(),user.getEmail(),token);
        return dto;
    }
}