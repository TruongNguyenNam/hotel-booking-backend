package com.example.hotel_booking.dto.request.hotel;

import com.example.hotel_booking.entity.HotelCategory;
import com.example.hotel_booking.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalTime;

public record HotelRequest(
         String hotelName,
         Integer categoryId,
         String address,
         String ward,
         String district,
         String city,
         String description,
         LocalTime checkInTime,
         LocalTime checkOutTime

) {
}
