package com.example.hotel_booking.dto.response.hotel;

import com.example.hotel_booking.entity.HotelCategory;
import com.example.hotel_booking.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalTime;

public record HotelResponse(
        Integer id,
        Integer ownerId,
        String ownerName,
        Integer categoryId,
        String categoryName,
        String hotelName,
        String address,
        String ward,
        String district,
        String city,
//        BigDecimal latitude,
//        BigDecimal longitude,
//        String description,
//        LocalTime checkInTime,
//        LocalTime checkOutTime,
        Integer totalRooms,
        Float avgRating,
        Integer totalReviews,
        String status,
        Boolean isFeatured,

        String thumbnail

//        Instant createdAt,
//        Instant updatedAt
) {
}
