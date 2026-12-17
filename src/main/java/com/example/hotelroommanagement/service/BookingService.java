package com.example.hotelroommanagement.service;

import com.example.hotelroommanagement.dto.BookingRequestDto;
import com.example.hotelroommanagement.dto.BookingResponseDto;
import com.example.hotelroommanagement.entity.BookingEntity;
import com.example.hotelroommanagement.entity.RoomEntity;
import com.example.hotelroommanagement.mapper.BookingMapper;
import com.example.hotelroommanagement.repository.BookingRepository;
import com.example.hotelroommanagement.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final BookingMapper bookingMapper;


    public BookingResponseDto getBookingById(Long id) {
        var booking = bookingRepository.findById(id).orElseThrow(() -> new RuntimeException("Booking not found"));
        return new BookingResponseDto(booking.getCustomerFirstName()
                , booking.getCustomerLastName()
                , booking.getCustomerEmail()
                , booking.getCustomerPhoneNumber()
                , booking.getRoomId()
                , booking.getCheckInDate()
                , booking.getCheckOutDate()
                , booking.getNumberOfGuests());
    }
}

