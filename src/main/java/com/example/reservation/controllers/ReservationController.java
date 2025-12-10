package com.example.reservation.controllers;


import com.example.reservation.dtos.response.AddReservationResDto;
import com.example.reservation.services.ReservationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@Tag(name = "Reservation", description = "Endpoint for Reserving")
@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @Operation(summary = "reservation endpoint")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Reserved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "401", description = "Unauthorized access"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    @PostMapping("/")
    public ResponseEntity<AddReservationResDto> addReservation(@RequestParam Long userId) {
        return new ResponseEntity<>(reservationService.addReservation(userId), HttpStatus.CREATED);
    }

    @Operation(summary = "cancel reservation endpoint")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reserve successfully canceled"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "401", description = "Unauthorized access"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelReservation(@PathVariable Long id) {
        reservationService.cancelReservation(id);
        return ResponseEntity.ok().build();
    }
}
