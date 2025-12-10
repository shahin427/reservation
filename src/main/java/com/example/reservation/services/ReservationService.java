package com.example.reservation.services;

import com.example.reservation.dtos.response.AddReservationResDto;

public interface ReservationService {
    AddReservationResDto addReservation(Long userId);

    void cancelReservation(Long id);

}
