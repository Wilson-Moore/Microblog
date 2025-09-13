package com.example.backend.mapper;

import com.example.backend.dto.FollowDto;
import com.example.backend.model.Follow;
import com.example.backend.model.User;

public class FollowMapper 
{
    public static FollowDto toFollowingDto(Follow follower)
    {
        return new FollowDto(follower.getId(), UserMapper.toDto(follower.getFollowing()), follower.getFollowedAt());
    }

    public static FollowDto toFollwerDto(Follow follower)
    {
        return new FollowDto(follower.getId(), UserMapper.toDto(follower.getUser()), follower.getFollowedAt());
    }

    public static Follow toEntity(User user,User following)
    {
        Follow follow=new Follow();
        follow.setUser(user);
        follow.setFollowing(following);
        return follow;
    }
}
