package com.example.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.backend.dto.LikedPostsDto;
import com.example.backend.dto.UserLikesDto;
import com.example.backend.mapper.LikeMapper;
import com.example.backend.model.Like;
import com.example.backend.model.Post;
import com.example.backend.model.User;
import com.example.backend.repository.LikeRepository;
import com.example.backend.repository.PostRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.request.LikeRequest;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LikeService 
{
    private final LikeRepository likeRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public UserLikesDto createLike(LikeRequest request)
    {
        Post post=postRepository.findById(request.postId()).orElseThrow(()->new IllegalStateException("Post not Found"));
        User user=userRepository.findById(request.userId()).orElseThrow(()->new IllegalStateException("User not Found"));
        if (likeRepository.existsByUserIdAndPostId(user.getId(), post.getId())) 
        {
            throw new IllegalStateException("User already liked this post");
        }
        Like like=LikeMapper.toEntity(post, user);
        return LikeMapper.toUserLikesDto(likeRepository.save(like));
    }

    public void deleteLike(Integer id)
    {
        likeRepository.deleteById(id);
    }

    public List<LikedPostsDto> getLikesByUser(Integer id) 
    {
        return likeRepository.findByUserId(id).stream().map(LikeMapper::toLikedPosts).toList();   
    }
}
