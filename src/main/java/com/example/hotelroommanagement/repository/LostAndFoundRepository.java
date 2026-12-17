package com.example.hotelroommanagement.repository;

import com.example.hotelroommanagement.entity.LostAndFoundEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LostAndFoundRepository extends JpaRepository <LostAndFoundEntity, Long> {
}
