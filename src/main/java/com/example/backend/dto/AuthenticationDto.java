package com.example.backend.dto;

public record AuthenticationDto(
    Integer id,
    String email,
    String token
) {
    
}
