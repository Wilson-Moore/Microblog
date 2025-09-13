package com.example.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.model.Like;

public interface LikeRepository extends JpaRepository<Like, Integer>
{
    boolean existsByUserIdAndPostId(Integer userId, Integer postId);
}
