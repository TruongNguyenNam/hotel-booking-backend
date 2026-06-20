package com.example.hotel_booking.dto.request.hotel;

import java.time.LocalTime;
import java.util.List;

public record HotelUpdateRequest(
        String hotelName,
        Integer categoryId,
        String address,
        String ward,
        String district,
        String city,
        String description,
        LocalTime checkInTime,
        LocalTime checkOutTime,
        List<Integer> removeImageIds
) {
}
