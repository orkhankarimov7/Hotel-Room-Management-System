package com.example.hotelroommanagement.entity;

import com.example.hotelroommanagement.enums.RoomStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@Entity
@Table (name = "rooms")
public class RoomEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer roomNumber;
    private String roomType;
    private Integer price;
    private Integer capacity;
    @Enumerated(EnumType.STRING)
    private RoomStatus roomStatus;
}
