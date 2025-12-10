package com.example.reservation.mappers;

import com.example.reservation.dtos.response.AvailableSlotResDto;
import com.example.reservation.entities.AvailableSlot;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SlotMapper {

    AvailableSlotResDto toDto(AvailableSlot slot);

    List<AvailableSlotResDto> toDtoList(List<AvailableSlot> slots);
}
