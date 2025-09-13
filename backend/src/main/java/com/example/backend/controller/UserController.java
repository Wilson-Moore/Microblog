package com.example.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dto.FollowDto;
import com.example.backend.dto.LikedPostsDto;
import com.example.backend.dto.PostDto;
import com.example.backend.dto.UserDto;
import com.example.backend.service.UserService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("api/users")
@AllArgsConstructor
public class UserController 
{
    private final UserService userService;

    @GetMapping("{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Integer id)
    {
        return ResponseEntity.ok(userService.getUser(id));
    }

    @GetMapping("{id}/posts")
    public ResponseEntity<List<PostDto>> getPostsByUser(@PathVariable Integer id)
    {
        return ResponseEntity.ok(userService.getPosts(id));
    }

    @GetMapping("{id}/likes")
    public ResponseEntity<List<LikedPostsDto>> getlikedPost(@PathVariable Integer id) 
    {
        return ResponseEntity.ok(userService.getLikedPosts(id));
    }

    @GetMapping("{id}/followings")
    public ResponseEntity<List<FollowDto>> getFollowings(@PathVariable Integer id) 
    {
        return ResponseEntity.ok(userService.getFollowings(id));
    }

    @GetMapping("{id}/followers")
    public ResponseEntity<List<FollowDto>> getFollowers(@PathVariable Integer id) 
    {
        return ResponseEntity.ok(userService.getFollowers(id));
    }
}
