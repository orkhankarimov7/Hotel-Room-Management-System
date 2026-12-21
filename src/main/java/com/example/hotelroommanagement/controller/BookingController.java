package com.example.hotelroommanagement.controller;

import com.example.hotelroommanagement.dto.BookingRequestDto;
import com.example.hotelroommanagement.dto.BookingResponseDto;
import com.example.hotelroommanagement.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponseDto createBooking(@RequestBody BookingRequestDto bookingRequestDto){
        return bookingService.createBooking(bookingRequestDto);
    }

    @GetMapping("/{id}")
    public BookingResponseDto getBookingById(@PathVariable Long id){
        return bookingService.getBookingById(id);
    }

    @GetMapping
    public List<BookingResponseDto> getAllBooking (){
        return bookingService.getAllBookings();
    }

    @PatchMapping("/{id}/cancel")
    public BookingResponseDto cancelBooking (@PathVariable Long id){
        return bookingService.cancelBooking(id);
    }

    @PatchMapping("/{id}/check-in")
    public BookingResponseDto checkIn (@PathVariable Long id){
        return bookingService.checkIn(id);
    }

    @PatchMapping("/{id}/check-out")
    public BookingResponseDto checkOut (@PathVariable Long id){
        return bookingService.checkOut(id);
    }
}
