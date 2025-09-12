package com.example.backend.mapper;

import com.example.backend.dto.PostDto;
import com.example.backend.model.Post;
import com.example.backend.model.User;
import com.example.backend.request.PostRequest;

public class PostMapper 
{
    public static PostDto toDto(Post post)
    {
        return new PostDto(post.getId(),post.getUser().displayUsername(),post.getContent());
    }

    public static Post toEntity(PostRequest request,User user)
    {
        Post post=new Post();
        post.setContent(request.content());
        post.setUser(user);
        return post;
    }
}
