package com.example.hotel_booking.service.impl;

import com.example.hotel_booking.dto.request.category.HotelCategoryRequest;
import com.example.hotel_booking.dto.response.category.HotelCategoryResponse;
import com.example.hotel_booking.entity.HotelCategory;
import com.example.hotel_booking.mapper.HotelCategoryMapper;
import com.example.hotel_booking.repository.HotelCategoryRepository;
import com.example.hotel_booking.service.HotelCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelCategoryImpl implements HotelCategoryService {

    private final HotelCategoryRepository hotelCategoryRepository;

    private final HotelCategoryMapper hotelCategoryMapper;

    @Override
    public List<HotelCategoryResponse> getAll() {
        List<HotelCategory> hotelCategories = hotelCategoryRepository.findAll();

         return hotelCategoryMapper.toResponse(hotelCategories);
    }

    @Override
    public HotelCategoryResponse create(HotelCategoryRequest hotelCategoryRequest) {
        HotelCategory category = hotelCategoryMapper.toEntity(hotelCategoryRequest);
        HotelCategory savedHotelCategory = hotelCategoryRepository.save(category);
        return hotelCategoryMapper.toResponse(savedHotelCategory);
    }

    @Override
    public HotelCategoryResponse update(Integer id, HotelCategoryRequest categoryRequest) {
        HotelCategory category = hotelCategoryRepository.findById(id).orElseThrow(() ->
                new IllegalArgumentException("hotel_category is not found" + id));
        category.setCategoryName(categoryRequest.categoryName());
        category.setDescription(categoryRequest.description());
        category.setIcon(categoryRequest.icon());
        HotelCategory savedHotelCategory = hotelCategoryRepository.save(category);
        return hotelCategoryMapper.toResponse(category);
    }
}
