package com.example.hotel_booking.repository;

import com.example.hotel_booking.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository extends JpaRepository<Service, Integer> {
}