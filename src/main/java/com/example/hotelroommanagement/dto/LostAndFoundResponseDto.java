package com.example.hotelroommanagement.dto;

import com.example.hotelroommanagement.enums.LostAndFoundStatus;
import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class LostAndFoundResponseDto {

    private Long id;
    private Long roomId;
    private String itemName;
    private String description;
    private LocalDate foundDate;
    private String foundBy;
    private LostAndFoundStatus lostAndFoundStatus;
}