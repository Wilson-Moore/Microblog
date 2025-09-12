package com.example.backend.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;

public record RegistrationRequest(
    @NotBlank String username,
    @NotBlank String email,
    @NotBlank String password,
    @NotBlank @JsonProperty("password_check") String passwordCheck
) {
    
}
