package com.example.reservation.dtos.response;


import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddReservationResDto {
    private Long id;
    private Long userId;
    private AvailableSlotResDto slot;
    private LocalDateTime createdAt;
}
