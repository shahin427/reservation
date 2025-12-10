package com.example.reservation.services.impl;

import com.example.reservation.dtos.response.AddReservationResDto;
import com.example.reservation.entities.AvailableSlot;
import com.example.reservation.entities.Reservation;
import com.example.reservation.entities.User;
import com.example.reservation.exceptions.NotFoundException;
import com.example.reservation.mappers.ReservationMapper;
import com.example.reservation.repositories.SlotRepository;
import com.example.reservation.repositories.ReservationRepository;
import com.example.reservation.repositories.UserRepository;
import com.example.reservation.services.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final UserRepository userRepository;
    private final SlotRepository availableSlotRepository;
    private final ReservationMapper reservationMapper;
    private final ReservationRepository reservationRepository;

    @Override
    @CacheEvict(value = "slots", key = "#result.slot.startTime.toLocalDate().toString()")
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public AddReservationResDto addReservation(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User with id " + userId + " not found..", HttpStatus.NOT_FOUND));

        AvailableSlot slot = availableSlotRepository.findTopByIsReservedFalseAndStartTimeGreaterThanEqualOrderByStartTimeAsc(LocalDateTime.now())
                .orElseThrow(() -> new NotFoundException("No available slot", HttpStatus.NOT_FOUND));

        slot.setIsReserved(true);
        Reservation reservation = Reservation.builder()
                .slot(slot)
                .user(user)
                .build();
        Reservation savedEntity = reservationRepository.save(reservation);

        return reservationMapper.toAddResDto(savedEntity);
    }

    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED)
    @CacheEvict(value = "slots", allEntries = true)
    public void cancelReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Reservation with id " + id + " not found..", HttpStatus.NOT_FOUND));
        AvailableSlot slot = reservation.getSlot();
        slot.setIsReserved(false);
        reservationRepository.delete(reservation);
    }
}
