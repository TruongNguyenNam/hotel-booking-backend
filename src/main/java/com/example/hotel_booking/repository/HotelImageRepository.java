package com.example.hotel_booking.repository;

import com.example.hotel_booking.entity.HotelImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HotelImageRepository extends JpaRepository<HotelImage, Integer> {

    // đại diện hotel lúc đầu
    Optional<HotelImage> findByHotelIdAndIsPrimaryTrue(Integer hotelId);

    List<HotelImage> findByHotelId(Integer hotelId);




}