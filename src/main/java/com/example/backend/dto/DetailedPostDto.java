package com.example.backend.dto;

import java.util.List;

public record DetailedPostDto(
    Integer id,
    String username,
    String content,
    List<UserLikesDto> likes
) {
    
}
