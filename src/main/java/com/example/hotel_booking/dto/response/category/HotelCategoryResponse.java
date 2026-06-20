package com.example.hotel_booking.dto.response.category;

public record HotelCategoryResponse(
        Integer id,
        String categoryName,
        String description,
        String icon
) {
}
