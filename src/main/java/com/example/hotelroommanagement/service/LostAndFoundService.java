package com.example.hotelroommanagement.service;

import com.example.hotelroommanagement.mapper.LostAndFoundMapper;
import com.example.hotelroommanagement.repository.LostAndFoundRepository;
import com.example.hotelroommanagement.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LostAndFoundService {

    private final LostAndFoundRepository lostAndFoundRepository;
    private final RoomRepository roomRepository;
    private final LostAndFoundMapper lostAndFoundMapper;

}
