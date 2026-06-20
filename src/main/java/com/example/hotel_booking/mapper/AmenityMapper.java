package com.example.hotel_booking.mapper;

import com.example.hotel_booking.dto.request.amenity.AmenityRequest;
import com.example.hotel_booking.dto.response.amenity.AmenityResponse;
import com.example.hotel_booking.entity.Amenity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AmenityMapper {
    @Mapping(target ="amenityTypeName", source = "amenityType.typeName")
    @Mapping(target = "amenityTypeId",source = "amenityType.id")
    @Mapping(target = "amenityTypeIcon",source = "amenityType.icon")
    @Mapping(target = "hotelName",source = "hotel.hotelName")
    @Mapping(target = "hotelId",source = "hotel.id")
    AmenityResponse toResponse(Amenity amenity);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "hotel", ignore = true)
    @Mapping(target = "amenityType", ignore = true)
    Amenity toEntity(AmenityRequest amenityRequest);

}
