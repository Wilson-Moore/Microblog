package com.example.backend.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotNull;

public record FollowRequest(
    @NotNull @JsonProperty("user_id") Integer userId,
    @NotNull @JsonProperty("following_id") Integer followingId
) {
    
}
