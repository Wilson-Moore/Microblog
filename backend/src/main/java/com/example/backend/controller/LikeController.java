package com.example.backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dto.UserLikesDto;
import com.example.backend.request.LikeRequest;
import com.example.backend.service.LikeService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("api/likes")
@AllArgsConstructor
public class LikeController 
{
    private final LikeService likeService;

    @PostMapping
    public ResponseEntity<UserLikesDto> likePost(@Valid @RequestBody LikeRequest request) 
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(likeService.createLike(request));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> unlikePost(@PathVariable Integer id) 
    {
        likeService.deleteLike(id);
        return ResponseEntity.noContent().build();
    }    
}
