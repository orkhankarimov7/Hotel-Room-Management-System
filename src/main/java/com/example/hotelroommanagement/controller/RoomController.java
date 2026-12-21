package com.example.hotelroommanagement.controller;

import com.example.hotelroommanagement.entity.RoomEntity;
import com.example.hotelroommanagement.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor

public class RoomController {

    private final RoomService roomService;

    @PatchMapping("/{id}/maintenance")
    public RoomEntity maintenance (@PathVariable Long id){
        return roomService.roomMaintenance(id);
    }

    @PatchMapping("/{id}/available")
    public RoomEntity available (@PathVariable Long id){
        return roomService.completeMaintenance(id);
    }
}
