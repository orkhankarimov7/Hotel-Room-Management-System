package com.example.hotelroommanagement.entity;

import com.example.hotelroommanagement.enums.LostAndFoundStatus;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "lost_and_found")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class LostAndFoundEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "room_id")
    private Long roomId;
    @Column(name = "item_name")
    private String itemName;
    private String description;
    @Column(name = "found_date")
    private LocalDate foundDate;
    @Column(name = "found_by")
    private String foundBy;
    @Enumerated(EnumType.STRING)
    private LostAndFoundStatus status;
}