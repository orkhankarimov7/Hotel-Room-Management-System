package com.example.hotelroommanagement.mapper;

import com.example.hotelroommanagement.dto.LostAndFoundRequestDto;
import com.example.hotelroommanagement.dto.LostAndFoundResponseDto;
import com.example.hotelroommanagement.entity.LostAndFoundEntity;
import com.example.hotelroommanagement.enums.LostAndFoundStatus;
import org.springframework.stereotype.Component;

@Component
public class LostAndFoundMapper {

    public static LostAndFoundEntity mapToEntity (LostAndFoundRequestDto lostAndFoundRequestDto) {
        return LostAndFoundEntity.builder()
                .roomId(lostAndFoundRequestDto.getRoomId())
                .itemName(lostAndFoundRequestDto.getItemName())
                .foundBy(lostAndFoundRequestDto.getFoundBy())
                .description(lostAndFoundRequestDto.getDescription())
                .foundDate(lostAndFoundRequestDto.getFoundDate())
                .status(LostAndFoundStatus.FOUND)
                .build();
    }

    public static LostAndFoundResponseDto mapToResponse(LostAndFoundEntity lostAndFoundEntity){
        return LostAndFoundResponseDto.builder()
                .description(lostAndFoundEntity.getDescription())
                .id(lostAndFoundEntity.getId())
                .roomId(lostAndFoundEntity.getRoomId())
                .itemName(lostAndFoundEntity.getItemName())
                .foundBy(lostAndFoundEntity.getFoundBy())
                .foundDate(lostAndFoundEntity.getFoundDate())
                .lostAndFoundStatus(lostAndFoundEntity.getStatus())
                .build();

    }
}
