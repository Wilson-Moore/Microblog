package com.example.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.model.Post;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Integer>
{
    List<Post> findByUserId(Integer id);
}
