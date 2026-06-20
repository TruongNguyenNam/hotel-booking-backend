package com.example.hotel_booking.repository;

import com.example.hotel_booking.entity.RoomPricing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomPricingRepository extends JpaRepository<RoomPricing, Integer> {
}