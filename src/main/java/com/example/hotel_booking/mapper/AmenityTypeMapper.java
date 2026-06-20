package com.example.hotel_booking.mapper;

import com.example.hotel_booking.dto.request.amenity.AmenityRequest;
import com.example.hotel_booking.dto.request.amenity_type.AmenityTypeRequest;
import com.example.hotel_booking.dto.response.amenity_type.AmenityTypeResponse;
import com.example.hotel_booking.entity.Amenity;
import com.example.hotel_booking.entity.AmenityType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AmenityTypeMapper {


    AmenityTypeResponse toResponse(AmenityType amenity);

    AmenityType toEntity(AmenityTypeRequest amenityTypeRequest);


}
