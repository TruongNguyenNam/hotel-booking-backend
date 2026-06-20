package com.example.hotel_booking.service;

import com.example.hotel_booking.dto.request.hotel.HotelRequest;
import com.example.hotel_booking.dto.request.hotel.HotelUpdateRequest;
import com.example.hotel_booking.dto.response.hotel.HotelDetailResponse;
import com.example.hotel_booking.dto.response.hotel.HotelResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface HotelService {

    List<HotelResponse> getAll();

    HotelDetailResponse findById(Integer id);

    void createHotel(HotelRequest request, List<MultipartFile> images);


     void updateHotel(Integer id, HotelUpdateRequest request, List<MultipartFile> images);


}
