package com.example.hotel_booking.repository;

import com.example.hotel_booking.entity.BookingService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingServiceRepository extends JpaRepository<BookingService, Integer> {
}