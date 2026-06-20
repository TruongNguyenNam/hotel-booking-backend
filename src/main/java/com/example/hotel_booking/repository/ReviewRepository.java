package com.example.hotel_booking.repository;

import com.example.hotel_booking.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Integer> {
}