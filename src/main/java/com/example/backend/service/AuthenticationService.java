package com.example.backend.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.backend.dto.AuthenticationDto;
import com.example.backend.mapper.AuthenticationMapper;
import com.example.backend.mapper.UserMapper;
import com.example.backend.model.User;
import com.example.backend.repository.UserRepository;
import com.example.backend.request.AuthenticationRequest;
import com.example.backend.request.RegistrationRequest;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthenticationService 
{
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final BCryptPasswordEncoder passwordEncoder;

    public boolean checkIfEmailTaken(String email)
    {
        return (userRepository.existsByEmail(email)) ? true : false;
    }

    public AuthenticationDto register(RegistrationRequest request) 
    {
        if (checkIfEmailTaken(request.email()) || !request.password().equals(request.passwordCheck())) 
        {
            throw new IllegalStateException("Email or password error");    
        }
        User user=UserMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.password()));
        String jwtToken=jwtService.generateToken(userRepository.save(user));
        return AuthenticationMapper.toDto(user,jwtToken);
    }

    public AuthenticationDto authenticate(AuthenticationRequest request) 
    {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        User user=userRepository.findByEmail(request.email()).orElseThrow(()->new IllegalStateException("Email or password incorrect"));
        String jwtToken=jwtService.generateToken(user);
        return AuthenticationMapper.toDto(user,jwtToken);   
    }
}
