package com.example.backend.service;

import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.backend.mapper.UserMapper;
import com.example.backend.model.User;
import com.example.backend.repository.UserRepository;
import com.example.backend.request.RegistrationRequest;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService 
{

    private final BCryptPasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public boolean checkIfEmailTaken(String email)
    {
        return (userRepository.existsByEmail(email)) ? true : false;
    }

    public User createUser(RegistrationRequest request)
    {
        if (checkIfEmailTaken(request.email())) 
        {
            throw new IllegalStateException("Email taken");    
        }
        User user=UserMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.password()));
        return userRepository.save(user);
    }

    public Optional<User> getUserByEmail(String email)
    {
        return userRepository.findByEmail(email);
    }
}
