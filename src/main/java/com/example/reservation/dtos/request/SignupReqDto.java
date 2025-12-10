package com.example.reservation.dtos.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
public class SignupReqDto {

    @NotEmpty(message = "username should not be empty")
    private String username;

    @NotEmpty(message = "password should not be empty")
    private String password;

    @NotEmpty(message = "email should not be empty")
    @Email(message = "Email format is invalid")
    private String email;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

}
