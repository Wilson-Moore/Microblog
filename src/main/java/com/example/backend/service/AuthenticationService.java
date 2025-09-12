package com.example.backend.service;

import java.util.HashMap;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.example.backend.dto.AuthenticationDto;
import com.example.backend.mapper.AuthenticationMapper;
import com.example.backend.model.User;
import com.example.backend.request.AuthenticationRequest;
import com.example.backend.request.RegistrationRequest;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthenticationService 
{
    private final UserService userService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationDto register(RegistrationRequest request) 
    {
        User user=userService.createUser(request);
        String jwtToken=jwtService.generateToken(new HashMap<>(), user);
        return AuthenticationMapper.toDto(jwtToken);
    }

    public AuthenticationDto authenticate(AuthenticationRequest request) 
    {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        User user=userService.getUserByEmail(request.email()).orElseThrow(()->new IllegalStateException("User not found"));
        String jwtToken=jwtService.generateToken(new HashMap<>(), user);
        return AuthenticationMapper.toDto(jwtToken);   
    }
}
