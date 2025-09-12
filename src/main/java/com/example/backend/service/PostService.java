package com.example.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.backend.dto.PostDto;
import com.example.backend.mapper.PostMapper;
import com.example.backend.model.Post;
import com.example.backend.model.User;
import com.example.backend.repository.PostRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.request.PostRequest;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PostService 
{
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public List<PostDto> getAllPosts()
    {
        return postRepository.findAll().stream().map(PostMapper::toDto).toList();
    }

    public PostDto createPost(PostRequest request)
    {
        User user=userRepository.findById(request.userId()).orElseThrow(()->new IllegalStateException("User not Found"));
        Post post=PostMapper.toEntity(request,user);
        return PostMapper.toDto(postRepository.save(post));
    }

    public PostDto getPost(Integer id)
    {
        Post post=postRepository.findById(id).orElseThrow(()->new IllegalStateException("Post not Found"));
        return PostMapper.toDto(post);
    }

    public List<PostDto> getPostsByUser(Integer id)
    {
        return postRepository.findByUserId(id).stream().map(PostMapper::toDto).toList();
    }

    public PostDto updatePost(Integer id,PostRequest request)
    {
        Post post=postRepository.findById(id).orElseThrow(()->new IllegalStateException("Post not Found"));
        User user=userRepository.findById(request.userId()).orElseThrow(()->new IllegalStateException("User not Found"));
        post.setContent(request.content());
        post.setUser(user);
        return PostMapper.toDto(postRepository.save(post));
    }

    public void deletePost(Integer id)
    {
        postRepository.deleteById(id);
    }
}
