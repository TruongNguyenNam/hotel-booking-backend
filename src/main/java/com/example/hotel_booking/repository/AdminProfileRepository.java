package com.example.hotel_booking.repository;

import com.example.hotel_booking.entity.AdminProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminProfileRepository extends JpaRepository<AdminProfile, Integer> {
}