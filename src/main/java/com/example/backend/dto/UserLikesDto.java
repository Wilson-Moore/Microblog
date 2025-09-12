package com.example.backend.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public record UserLikesDto(
    Integer id,
    @JsonProperty("user_id") Integer userId,
    String username,
    @JsonProperty("liked_at") @JsonFormat(pattern = "yyyy-MM-dd HH:mm:SS") LocalDateTime likedAt
) {
    
}
