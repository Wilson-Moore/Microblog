package com.example.backend.mapper;

import com.example.backend.dto.UserDto;
import com.example.backend.model.User;
import com.example.backend.request.RegistrationRequest;

public class UserMapper 
{
    public static UserDto toDto(User user)
    {
        return new UserDto(user.getId(),user.displayUsername(),user.getEmail());
    }
    public static User toEntity(RegistrationRequest request) 
    {
        User user=new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        return user;
    }
}