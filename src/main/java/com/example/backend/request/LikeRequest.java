package com.example.backend.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotNull;

public record LikeRequest(
    @NotNull @JsonProperty("user_id") Integer userId,
    @NotNull @JsonProperty("post_id") Integer postId
) {
    
}
