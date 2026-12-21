package com.example.hotelroommanagement.service;

import com.example.hotelroommanagement.dto.BookingRequestDto;
import com.example.hotelroommanagement.dto.BookingResponseDto;
import com.example.hotelroommanagement.entity.BookingEntity;
import com.example.hotelroommanagement.entity.RoomEntity;
import com.example.hotelroommanagement.enums.BookingStatus;
import com.example.hotelroommanagement.enums.RoomStatus;
import com.example.hotelroommanagement.exception.BookingNotFoundException;
import com.example.hotelroommanagement.exception.InvalidBookingException;
import com.example.hotelroommanagement.exception.RoomNotAvailableException;
import com.example.hotelroommanagement.exception.RoomNotFoundException;
import com.example.hotelroommanagement.mapper.BookingMapper;
import com.example.hotelroommanagement.repository.BookingRepository;
import com.example.hotelroommanagement.repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final BookingMapper bookingMapper;


    @Transactional
    public BookingResponseDto createBooking(BookingRequestDto bookingRequestDto) {

        RoomEntity room = roomRepository.findById(bookingRequestDto.getRoomId())
                .orElseThrow(() -> new RoomNotFoundException(bookingRequestDto.getRoomId()));

        if (room.getRoomStatus() != RoomStatus.AVAILABLE) {
            throw new RoomNotAvailableException(bookingRequestDto.getRoomId());
        }

        if (bookingRequestDto.getNumberOfGuests() > room.getCapacity()) {
            throw new InvalidBookingException("Number of guests exceeds room capacity");
        }

        if (bookingRequestDto.getCheckInDate().isBefore(LocalDate.now())) {
            throw new InvalidBookingException("Check-in date cannot be in the past");
        }

        if (!bookingRequestDto.getCheckInDate().isBefore(bookingRequestDto.getCheckOutDate())) {
            throw new InvalidBookingException("Check-in date must be before check-out date");
        }

        BookingEntity booking = BookingMapper.mapToBookingEntity(bookingRequestDto);

        BookingEntity savedBooking = bookingRepository.save(booking);

        return BookingMapper.mapToBookingResponseDto(savedBooking);
    }


    public BookingResponseDto getBookingById(Long id) {

        BookingEntity booking = bookingRepository.findById(id).orElseThrow(() -> new BookingNotFoundException(id));

        return BookingMapper.mapToBookingResponseDto(booking);
    }

    public List<BookingResponseDto> getAllBookings() {

        return bookingRepository.findAll()
                .stream()
                .map(BookingMapper::mapToBookingResponseDto)
                .toList();
    }

    @Transactional
    public BookingResponseDto cancelBooking (Long id){

        BookingEntity booking = bookingRepository.findById(id).orElseThrow(()-> new BookingNotFoundException(id));

        if (booking.getBookingStatus() == BookingStatus.CANCELLED || booking.getBookingStatus() == BookingStatus.CHECKED_OUT){
            throw new InvalidBookingException("Booking cannot be cancelled");

        }

        booking.setBookingStatus(BookingStatus.CANCELLED);

        return BookingMapper.mapToBookingResponseDto(bookingRepository.save(booking));
    }

    @Transactional
    public BookingResponseDto checkIn(Long id){

        BookingEntity booking = bookingRepository.findById(id).orElseThrow(()-> new BookingNotFoundException(id));

        if(booking.getBookingStatus() != BookingStatus.BOOKED){
            throw new InvalidBookingException("Only BOOKED reservations can check in");
        }

        if (LocalDate.now().isBefore(booking.getCheckOutDate())){
            throw new InvalidBookingException("Check-in date has not arrived");
        }

        RoomEntity room = roomRepository.findById(id).orElseThrow(()-> new RoomNotFoundException(id));

        if (room.getRoomStatus() != RoomStatus.AVAILABLE){
            throw new RoomNotAvailableException(id);
        }

        booking.setBookingStatus(BookingStatus.CHECKED_IN);
        room.setRoomStatus(RoomStatus.OCCUPIED);

        roomRepository.save(room);

        return BookingMapper.mapToBookingResponseDto(bookingRepository.save(booking));
    }

    @Transactional
    public BookingResponseDto checkOut(Long id){

        BookingEntity booking = bookingRepository.findById(id).orElseThrow(()-> new BookingNotFoundException(id));

        if (booking.getBookingStatus() != BookingStatus.CHECKED_IN){
            throw new InvalidBookingException("Booking must be CHECKED_IN before checkout");
        }

        RoomEntity room = roomRepository.findById(id).orElseThrow(()->new RoomNotFoundException(id));

        booking.setBookingStatus(BookingStatus.CHECKED_OUT);

        if (room.getRoomStatus() != RoomStatus.MAINTENANCE){
            room.setRoomStatus(RoomStatus.AVAILABLE);

        }

        roomRepository.save(room);

        return BookingMapper.mapToBookingResponseDto(bookingRepository.save(booking));
    }

}


