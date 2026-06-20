package com.example.hotel_booking.service;

import com.example.hotel_booking.dto.request.amenity.AmenityRequest;
import com.example.hotel_booking.dto.request.amenity_type.AmenityTypeRequest;
import com.example.hotel_booking.dto.response.amenity.AmenityResponse;
import com.example.hotel_booking.dto.response.amenity_type.AmenityTypeResponse;
import com.example.hotel_booking.entity.AmenityType;

import java.util.List;

public interface AmenityTypeService {

    List<AmenityTypeResponse> finAll();

    AmenityTypeResponse create(AmenityTypeRequest amenityTypeRequest);
    AmenityTypeResponse findById(Integer id);
}
