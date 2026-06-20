package com.example.hotel_booking.service;

import com.example.hotel_booking.dto.request.amenity.AmenityRequest;
import com.example.hotel_booking.dto.response.amenity.AmenityResponse;

import java.util.List;

public interface AmenityService {
    List<AmenityResponse> finAll();

    AmenityResponse create(AmenityRequest request);
    AmenityResponse findById(Integer id);

}
