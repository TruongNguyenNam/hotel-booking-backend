package com.example.hotel_booking.dto.response.hotel;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalTime;
import java.util.List;

public record HotelDetailResponse (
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
        BigDecimal latitude,
        BigDecimal longitude,
        String description,
        LocalTime checkInTime,
        LocalTime checkOutTime,
        Integer totalRooms,
        Float avgRating,
        Integer totalReviews,
        String status,
        Boolean isFeatured,

        String thumbnail,
        List<String> images,
        Instant createdAt,
        Instant updatedAt

){
}
