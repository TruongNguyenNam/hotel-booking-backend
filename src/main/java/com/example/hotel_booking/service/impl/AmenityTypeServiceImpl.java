package com.example.hotel_booking.service.impl;

import com.example.hotel_booking.dto.request.amenity_type.AmenityTypeRequest;
import com.example.hotel_booking.dto.response.amenity_type.AmenityTypeResponse;
import com.example.hotel_booking.entity.Amenity;
import com.example.hotel_booking.entity.AmenityType;
import com.example.hotel_booking.mapper.AmenityMapper;
import com.example.hotel_booking.mapper.AmenityTypeMapper;
import com.example.hotel_booking.repository.AmenityTypeRepository;
import com.example.hotel_booking.service.AmenityTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AmenityTypeServiceImpl implements AmenityTypeService {

    private final AmenityTypeRepository amenityTypeRepository;

    private final AmenityTypeMapper mapper;

    @Override
    public List<AmenityTypeResponse> finAll() {
        List<AmenityType> amenityTypeList = amenityTypeRepository.findAll();

       return amenityTypeList.stream().map(mapper::toResponse)
               .collect(Collectors.toList());

    }

    @Override
    public AmenityTypeResponse create(AmenityTypeRequest amenityTypeRequest) {
        AmenityType amenityType = mapper.toEntity(amenityTypeRequest);
        AmenityType saved =  amenityTypeRepository.save(amenityType);
        return mapper.toResponse(saved);
    }

    @Override
    public AmenityTypeResponse findById(Integer id) {
        return amenityTypeRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "AmenityType not found with id: " + id
                        ));
    }
}
