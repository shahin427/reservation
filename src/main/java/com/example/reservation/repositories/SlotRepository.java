package com.example.reservation.repositories;

import com.example.reservation.entities.AvailableSlot;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Repository
public interface SlotRepository extends JpaRepository<AvailableSlot, Long> {

    @Lock(value = LockModeType.PESSIMISTIC_WRITE)
    Optional<AvailableSlot> findTopByIsReservedFalseAndStartTimeGreaterThanEqualOrderByStartTimeAsc(LocalDateTime currentDate);
    @Query("select s from AvailableSlot s where s.isReserved = false  and s.startTime>= :startOfDay and s.startTime< :endOfDay")
    List<AvailableSlot> todayAvailableSlots(@Param("startOfDay") LocalDateTime startOfDay, @Param("endOfDay") LocalDateTime endOfDay);
}
