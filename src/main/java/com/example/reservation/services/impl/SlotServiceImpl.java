package com.example.reservation.services.impl;

import com.example.reservation.dtos.response.AvailableSlotResDto;
import com.example.reservation.entities.AvailableSlot;
import com.example.reservation.mappers.SlotMapper;
import com.example.reservation.repositories.SlotRepository;
import com.example.reservation.services.SlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SlotServiceImpl implements SlotService {

    private final SlotRepository slotRepository;
    private final SlotMapper slotMapper;

    @Override
    public List<AvailableSlotResDto> todayAvailableSlots(LocalDate localDate) {
        LocalDateTime startOfDay = localDate.atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);
        List<AvailableSlot> slots = slotRepository.todayAvailableSlots(startOfDay, endOfDay);
        return slotMapper.toDtoList(slots);
    }
}
