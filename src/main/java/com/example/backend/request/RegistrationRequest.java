package com.example.backend.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;

public record RegistrationRequest(
    @NotBlank @JsonProperty("first_name") String firstName,
    @NotBlank @JsonProperty("last_name") String lastName,
    @NotBlank String email,
    @NotBlank String password
) {
    
}
