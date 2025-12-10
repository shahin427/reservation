package com.example.reservation.dtos.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
public class UserResDto {

    private String email;
    private String username;
    private boolean registered;
}
