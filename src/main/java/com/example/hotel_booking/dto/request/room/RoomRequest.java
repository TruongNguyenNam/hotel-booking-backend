package com.example.hotel_booking.dto.request.room;

import com.example.hotel_booking.entity.Hotel;
import com.example.hotel_booking.entity.RoomImage;
import com.example.hotel_booking.entity.RoomType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public record RoomRequest(
         Integer hotelId,
         Integer typeID,
         String roomNumber,
         Integer floor,
         BigDecimal pricePerNight,
         BigDecimal weekendPrice,
         Integer maxGuests,
         String description

) {
}
