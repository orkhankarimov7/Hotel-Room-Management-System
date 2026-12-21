package com.example.hotelroommanagement.exception;

public class RoomNotAvailableException extends RuntimeException {
    public RoomNotAvailableException(Long id) {
        super("Room is not available!");
    }
}
