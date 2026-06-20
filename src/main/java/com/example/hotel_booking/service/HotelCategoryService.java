package com.example.hotel_booking.service;

import com.example.hotel_booking.dto.request.category.HotelCategoryRequest;
import com.example.hotel_booking.dto.response.category.HotelCategoryResponse;

import java.util.List;

public interface HotelCategoryService {


    List<HotelCategoryResponse> getAll();


    HotelCategoryResponse create(HotelCategoryRequest hotelCategoryRequest);


    HotelCategoryResponse update(Integer id, HotelCategoryRequest categoryRequest);





}
