package com.example.hotelroommanagement.repository;

import com.example.hotelroommanagement.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository <BookingEntity, Long > {

    List<BookingEntity> id(Long id);
}