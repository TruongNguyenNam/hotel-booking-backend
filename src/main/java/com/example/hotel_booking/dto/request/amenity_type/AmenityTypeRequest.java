package com.example.hotel_booking.dto.request.amenity_type;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AmenityTypeRequest(
         Integer id,
         String typeName,
         String icon
) {
}
