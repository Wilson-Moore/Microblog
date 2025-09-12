package com.example.backend.mapper;

import com.example.backend.model.User;
import com.example.backend.request.RegistrationRequest;

public class UserMapper 
{
    public static User toEntity(RegistrationRequest request) 
    {
        User user=new User();
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        return user;
    }
}