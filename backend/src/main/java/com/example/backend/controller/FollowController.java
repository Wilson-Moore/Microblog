package com.example.backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dto.FollowDto;
import com.example.backend.request.FollowRequest;
import com.example.backend.service.FollowService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("api/follows")
@AllArgsConstructor
public class FollowController 
{
    private final FollowService followService;

    @PostMapping
    public ResponseEntity<FollowDto> createFollow(@Valid @RequestBody FollowRequest request)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(followService.createFollow(request));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> unlikePost(@PathVariable Integer id) 
    {
        followService.deleteFollow(id);
        return ResponseEntity.noContent().build();
    }    
}
