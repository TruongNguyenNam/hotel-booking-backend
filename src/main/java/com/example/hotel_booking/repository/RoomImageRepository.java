package com.example.hotel_booking.repository;

import com.example.hotel_booking.entity.RoomImage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomImageRepository extends JpaRepository<RoomImage, Integer> {
}