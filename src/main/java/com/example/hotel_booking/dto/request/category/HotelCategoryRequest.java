package com.example.hotel_booking.dto.request.category;


public record HotelCategoryRequest(
        String categoryName,
        String description,
        String icon
) {
}
