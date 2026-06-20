package com.example.hotel_booking.dto.response.amenity;

import com.example.hotel_booking.entity.AmenityType;
import com.example.hotel_booking.entity.Hotel;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

public record AmenityResponse(
         Integer id,
         Integer hotelId,
         String hotelName,
         Integer amenityTypeId,
         String amenityTypeName,
         String amenityTypeIcon,
         String amenityName,


         Boolean isFeatured
) {


}
