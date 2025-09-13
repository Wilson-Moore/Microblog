package com.example.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.backend.dto.FollowDto;
import com.example.backend.dto.LikedPostsDto;
import com.example.backend.dto.PostDto;
import com.example.backend.dto.UserDto;
import com.example.backend.mapper.FollowMapper;
import com.example.backend.mapper.LikeMapper;
import com.example.backend.mapper.PostMapper;
import com.example.backend.mapper.UserMapper;
import com.example.backend.model.User;
import com.example.backend.repository.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService 
{
    private final UserRepository userRepository;

    public UserDto getUser(Integer id)
    {
        User user=userRepository.findById(id).orElseThrow(()->new IllegalStateException("User not found"));
        return UserMapper.toDto(user);
    }

    public List<PostDto> getPosts(Integer id)
    {
        User user=userRepository.findById(id).orElseThrow(()->new IllegalStateException("User not found"));
        return user.getPosts().stream().map(PostMapper::toDto).toList();
    }

    public List<LikedPostsDto> getLikedPosts(Integer id) 
    {
        User user=userRepository.findById(id).orElseThrow(()->new IllegalStateException("User not found"));
        return user.getLikes().stream().map(LikeMapper::toLikedPosts).toList();   
    }

    public List<FollowDto> getFollowings(Integer id) 
    {
        User user=userRepository.findById(id).orElseThrow(()->new IllegalStateException("User not found"));
        return user.getFollowings().stream().map(FollowMapper::toFollowingDto).toList();   
    }

    public List<FollowDto> getFollowers(Integer id) 
    {
        User user=userRepository.findById(id).orElseThrow(()->new IllegalStateException("User not found"));
        return user.getFollowers().stream().map(FollowMapper::toFollwerDto).toList();   
    }
}
