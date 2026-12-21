package com.example.hotelroommanagement.service;

import com.example.hotelroommanagement.entity.RoomEntity;
import com.example.hotelroommanagement.enums.RoomStatus;
import com.example.hotelroommanagement.exception.InvalidStatusException;
import com.example.hotelroommanagement.exception.RoomNotFoundException;
import com.example.hotelroommanagement.repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoomService {

    public final RoomRepository roomRepository;

    @Transactional
    public RoomEntity roomMaintenance (Long id){

        RoomEntity room = roomRepository.findById(id).orElseThrow(()-> new RoomNotFoundException(id));

        if (room.getRoomStatus() == RoomStatus.OCCUPIED){
            throw new InvalidStatusException("Occupied room cannot be maked for maintenance");
        }

        if (room.getRoomStatus() == RoomStatus.MAINTENANCE){
            throw new InvalidStatusException("Room is already under maintenance");
        }

        room.setRoomStatus(RoomStatus.MAINTENANCE);

         return roomRepository.save(room);
    }

    @Transactional
    public RoomEntity completeMaintenance (Long id){
        RoomEntity room = roomRepository.findById(id).orElseThrow(()-> new RoomNotFoundException(id));

        if (room.getRoomStatus() != RoomStatus.MAINTENANCE){
            throw new InvalidStatusException("Room is not under maintenance");
        }

        room.setRoomStatus(RoomStatus.AVAILABLE);
        return roomRepository.save(room);

    }
}
