package com.example.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.model.Follow;



public interface FollowRepository extends JpaRepository<Follow ,Integer>
{
    boolean existsByUserIdAndFollowingId(Integer userId, Integer followingId);
}
