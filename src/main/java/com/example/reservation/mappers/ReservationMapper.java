package com.example.reservation.mappers;

import com.example.reservation.dtos.response.AddReservationResDto;
import com.example.reservation.entities.Reservation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

     @Mapping(source = "user.id", target = "userId")
     @Mapping(target = "slot", source = "slot")
     AddReservationResDto toAddResDto(Reservation reservation);
}
