package com.example.reservation.exceptions;

import org.springframework.http.HttpStatus;

public class TokenException extends AppException{

    public TokenException(String msg, HttpStatus status) {
        super(msg, status);
    }
}
