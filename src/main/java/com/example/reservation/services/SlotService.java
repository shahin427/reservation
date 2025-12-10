package com.example.reservation.services;


import com.example.reservation.dtos.response.AvailableSlotResDto;

import java.time.LocalDate;
import java.util.List;

public interface SlotService {
    List<AvailableSlotResDto> todayAvailableSlots(LocalDate localDate);
}
