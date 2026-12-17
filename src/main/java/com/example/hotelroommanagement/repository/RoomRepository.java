package com.example.hotelroommanagement.repository;

import com.example.hotelroommanagement.entity.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository <RoomEntity, Long > {

}