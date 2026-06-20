package com.example.hotel_booking.repository;

import com.example.hotel_booking.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken,Integer> {

    Optional<RefreshToken> findByToken(String token);
    void deleteAllByUserId(Integer userId);


}
