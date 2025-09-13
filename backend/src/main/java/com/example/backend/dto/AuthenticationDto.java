package com.example.backend.dto;

public record AuthenticationDto(
    UserDto user,
    String token
) {
    
}
