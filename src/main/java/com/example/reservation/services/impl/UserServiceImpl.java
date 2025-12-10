package com.example.reservation.services.impl;

import com.example.reservation.dtos.request.LoginDto;
import com.example.reservation.dtos.request.SignupReqDto;
import com.example.reservation.dtos.response.UserResDto;
import com.example.reservation.entities.User;
import com.example.reservation.exceptions.BadRequestException;
import com.example.reservation.repositories.UserRepository;
import com.example.reservation.security.TokenUtils;
import com.example.reservation.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResDto signup(SignupReqDto req) {
        if (userRepository.findByUsername(req.getUsername()).isPresent()) {
            throw new BadRequestException("Entered username exists, please choose another username...", HttpStatus.BAD_REQUEST);
        }

        User userEntity = User.builder()
                .username(req.getUsername())
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .build();
        userRepository.save(userEntity);

        return UserResDto.builder()
                .username(req.getUsername())
                .email(req.getUsername())
                .registered(true)
                .build();
    }

    @Override
    public Map<String, String> login(LoginDto loginDto) {
        User user = userRepository.findByUsername(loginDto.getUsername()).orElseThrow(
                () -> new BadRequestException("Username or password is invalid", HttpStatus.BAD_REQUEST));

        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new BadRequestException("Username or password is invalid", HttpStatus.BAD_REQUEST);
        }

        String token = TokenUtils.generateToken(user);
        return Map.of("token", token);
    }
}
