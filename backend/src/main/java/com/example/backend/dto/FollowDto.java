package com.example.backend.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public record FollowDto(
    Integer id,
    UserDto user,
    @JsonProperty("followed_at") @JsonFormat(pattern = "yyyy-MM-dd HH:mm:SS") LocalDateTime followedAt
) {
    
}
