package com.example.backend.mapper;

import com.example.backend.dto.LikedPostsDto;
import com.example.backend.dto.UserLikesDto;
import com.example.backend.model.Like;
import com.example.backend.model.Post;
import com.example.backend.model.User;

public class LikeMapper 
{
    public static UserLikesDto toUserLikesDto(Like like)
    {
        return new UserLikesDto(like.getId(),like.getUser().getId(), like.getUser().displayUsername(), like.getLikedAt());
    }

    public static LikedPostsDto toLikedPosts(Like like)
    {
        return new LikedPostsDto(like.getId(),PostMapper.toDto(like.getPost()),like.getLikedAt());
    }

    public static Like toEntity(Post post, User user)
    {
        Like like=new Like();
        like.setPost(post);
        like.setUser(user);
        return like;
    }    
}
