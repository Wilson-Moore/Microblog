package com.example.backend.service;

import org.springframework.stereotype.Service;

import com.example.backend.dto.FollowDto;
import com.example.backend.mapper.FollowMapper;
import com.example.backend.model.Follow;
import com.example.backend.model.User;
import com.example.backend.repository.FollowRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.request.FollowRequest;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class FollowService 
{
    private final FollowRepository followRepository;
    private final UserRepository userRepository;

    public FollowDto createFollow(FollowRequest request)
    {
        User user=userRepository.findById(request.userId()).orElseThrow(()->new IllegalStateException("User not Found"));
        User following=userRepository.findById(request.followingId()).orElseThrow(()->new IllegalStateException("User not Found"));
        if (followRepository.existsByUserIdAndFollowingId(user.getId(), following.getId())) 
        {
            throw new IllegalStateException("User already is following "+following.displayUsername());
        }
        Follow follow=FollowMapper.toEntity(user, following);
        return FollowMapper.toFollowingDto(followRepository.save(follow));
    }

    public void deleteFollow(Integer id)
    {
        followRepository.deleteById(id);
    }
}
