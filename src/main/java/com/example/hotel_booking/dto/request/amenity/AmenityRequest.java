package com.example.hotel_booking.dto.request.amenity;

import com.example.hotel_booking.entity.AmenityType;
import com.example.hotel_booking.entity.Hotel;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

public record AmenityRequest(
         Integer hotelId,
         Integer amenityTypeId,
         String amenityName,
         Boolean isFeatured
) {
}
