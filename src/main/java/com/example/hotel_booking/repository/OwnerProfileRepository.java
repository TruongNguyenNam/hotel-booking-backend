package com.example.hotel_booking.repository;

import com.example.hotel_booking.entity.OwnerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnerProfileRepository extends JpaRepository<OwnerProfile, Integer> {
}