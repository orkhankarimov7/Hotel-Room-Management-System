package com.example.hotelroommanagement.dto;

import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class LostAndFoundRequestDto {

    private Long roomId;
    private String itemName;
    private String description;
    private LocalDate foundDate;
    private String foundBy;
}