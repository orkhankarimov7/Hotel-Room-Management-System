package com.example.hotelroommanagement.entity;

import com.example.hotelroommanagement.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "booking")
@Entity
@Builder
public class BookingEntity {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private String customerFirstName;
    private String customerLastName;
    private String customerEmail;
    private String customerPhoneNumber;
    private String roomId;
    private String checkInDate;
    private String checkOutDate;
    private Integer numberOfGuests;
    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus;
}
