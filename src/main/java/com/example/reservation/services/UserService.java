package com.example.reservation.services;


import com.example.reservation.dtos.request.LoginDto;
import com.example.reservation.dtos.request.SignupReqDto;
import com.example.reservation.dtos.response.UserResDto;

import java.util.Map;

public interface UserService {

    UserResDto signup(SignupReqDto req);

    Map<String, String> login(LoginDto loginDto);
}
