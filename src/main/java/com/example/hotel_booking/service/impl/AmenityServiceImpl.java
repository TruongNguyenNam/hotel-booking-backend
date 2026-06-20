package com.example.hotel_booking.service.impl;

import com.example.hotel_booking.dto.request.amenity.AmenityRequest;
import com.example.hotel_booking.dto.response.amenity.AmenityResponse;
import com.example.hotel_booking.entity.Amenity;
import com.example.hotel_booking.entity.AmenityType;
import com.example.hotel_booking.entity.Hotel;
import com.example.hotel_booking.mapper.AmenityMapper;
import com.example.hotel_booking.repository.AmenityRepository;
import com.example.hotel_booking.repository.AmenityTypeRepository;
import com.example.hotel_booking.repository.HotelRepository;
import com.example.hotel_booking.service.AmenityService;
import com.example.hotel_booking.service.AmenityTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AmenityServiceImpl implements AmenityService {

    private final AmenityRepository amenityRepository;

    private final AmenityMapper amenityMapper;

    private final HotelRepository hotelRepository;

    private final AmenityTypeRepository amenityTypeRepository;

    @Override
    public List<AmenityResponse> finAll() {
        List<Amenity> amenityResponseList = amenityRepository.findAll();
        return amenityResponseList.stream()
                .map(amenityMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AmenityResponse create(AmenityRequest request) {
        Hotel hotel = hotelRepository.findById(request.hotelId()).orElseThrow(
                () ->  new IllegalArgumentException("hotel is not found")
        );

        AmenityType amenityType = amenityTypeRepository.findById(request.amenityTypeId())
                .orElseThrow(() -> new IllegalArgumentException("amenityType is not found"));

        Amenity amenity = amenityMapper.toEntity(request);
        amenity.setHotel(hotel);
        amenity.setAmenityType(amenityType);
        Amenity amenitySaved = amenityRepository.save(amenity);

        return amenityMapper.toResponse(amenitySaved);
    }

    @Override
    public AmenityResponse findById(Integer id) {
        return amenityRepository.findById(id)
                .map(amenityMapper::toResponse)
                .orElseThrow(() ->
                        new IllegalArgumentException("amenity is not found with id" + id));
    }
}
