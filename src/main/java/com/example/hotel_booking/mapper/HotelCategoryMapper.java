package com.example.hotel_booking.mapper;

import com.example.hotel_booking.dto.request.category.HotelCategoryRequest;
import com.example.hotel_booking.dto.response.category.HotelCategoryResponse;
import com.example.hotel_booking.entity.HotelCategory;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface HotelCategoryMapper {

    HotelCategory toEntity(HotelCategoryRequest categoryRequest);

    HotelCategoryResponse toResponse(HotelCategory category);

    List<HotelCategoryResponse> toResponse(List<HotelCategory> categories);

}
