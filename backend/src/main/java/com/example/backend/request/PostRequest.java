package com.example.backend.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PostRequest(
    @NotNull @JsonProperty("user_id") Integer userId,
    @NotBlank String content
) {
    
}
