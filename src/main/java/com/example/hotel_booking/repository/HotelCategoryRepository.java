package com.example.hotel_booking.repository;

import com.example.hotel_booking.entity.HotelCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelCategoryRepository extends JpaRepository<HotelCategory, Integer> {
}