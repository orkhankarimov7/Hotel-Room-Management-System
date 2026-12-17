package com.example.hotelroommanagement.mapper;

import com.example.hotelroommanagement.dto.BookingRequestDto;
import com.example.hotelroommanagement.dto.BookingResponseDto;
import com.example.hotelroommanagement.entity.BookingEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.Mapping;

@Component
public class BookingMapper {

    public static BookingEntity mapToBookingEntity (BookingRequestDto bookingRequestDto) {
        return BookingEntity.builder()
                .customerFirstName(bookingRequestDto.getCustomerLastName())
                .customerLastName(bookingRequestDto.getCustomerLastName())
                .customerEmail(bookingRequestDto.getCustomerEmail())
                .customerPhoneNumber(bookingRequestDto.getCustomerPhoneNumber())
                .checkInDate(bookingRequestDto.getCheckInDate())
                .checkOutDate(bookingRequestDto.getCheckOutDate())
                .numberOfGuests(bookingRequestDto.getNumberOfGuests())
                .build();
    }

    public static BookingResponseDto mapToBookingResponseDto (BookingEntity bookingEntity){
        return  BookingResponseDto.builder()
                .customerFirstName(bookingEntity.getCustomerLastName())
                .customerLastName(bookingEntity.getCustomerLastName())
                .customerEmail(bookingEntity.getCustomerEmail())
                .customerPhoneNumber(bookingEntity.getCustomerPhoneNumber())
                .checkInDate(bookingEntity.getCheckInDate())
                .checkOutDate(bookingEntity.getCheckOutDate())
                .numberOfGuests(bookingEntity.getNumberOfGuests())
                .build();

    }


}
