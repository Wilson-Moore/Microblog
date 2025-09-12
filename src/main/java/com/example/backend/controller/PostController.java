package com.example.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dto.DetailedPostDto;
import com.example.backend.dto.PostDto;
import com.example.backend.request.PostRequest;
import com.example.backend.service.PostService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("api/posts")
@AllArgsConstructor
public class PostController 
{
    private final PostService postService;

    @GetMapping
    public ResponseEntity<List<PostDto>> getAllPosts()
    {
        return ResponseEntity.ok(postService.getAllPosts());
    }

    @PostMapping()
    public ResponseEntity<PostDto> createPost(@Valid @RequestBody PostRequest request) 
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(postService.createPost(request));
    }
    

    @GetMapping("{id}")
    public ResponseEntity<DetailedPostDto> getPost(@PathVariable Integer id)
    {
        return ResponseEntity.ok(postService.getPost(id));
    }

    @PutMapping("{id}")
    public ResponseEntity<PostDto> updatePost(@PathVariable Integer id,@Valid @RequestBody PostRequest request) 
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(postService.updatePost(id,request));
    }

    @GetMapping("user/{id}")
    public ResponseEntity<List<PostDto>> getPostsByUser(@PathVariable Integer id)
    {
        return ResponseEntity.ok(postService.getPostsByUser(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Integer id)
    {
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}
