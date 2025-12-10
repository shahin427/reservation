package com.example.reservation.dtos.response;

import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AvailableSlotResDto {

    private Long id;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Boolean isReserved;
}
