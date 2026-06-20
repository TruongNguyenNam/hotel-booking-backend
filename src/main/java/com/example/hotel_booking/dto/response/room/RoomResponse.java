package com.example.hotel_booking.dto.response.room;

import com.example.hotel_booking.entity.Hotel;
import com.example.hotel_booking.entity.RoomImage;
import com.example.hotel_booking.entity.RoomType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public record RoomResponse(
        Integer id,

        Integer hotelId,
        String hotelName,
        Integer typeID,
        String roomNumber,
        Integer floor,
        BigDecimal pricePerNight,
        BigDecimal weekendPrice,
        Integer maxGuests,
        String description,


         String status,
        // Status: trạng thái của phòng
        // Ví dụ:
        // AVAILABLE  : đang trống
        // BOOKED     : đã được đặt
        // MAINTENANCE: đang bảo trì
         Boolean isAvailable;

) {
}
