package com.example.hotel_booking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;


@Entity
@Table(name = "room_types")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomType {
    // ID loại phòng
    //
    // Ví dụ:
    // 1 = Deluxe
    // 2 = Suite
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;


    // Type Name:
    // Tên loại phòng
    //
    // Ví dụ:
    // Deluxe Room
    // Standard Room
    // VIP Room
    @Size(max = 100)
    @NotNull
    @Column(name = "type_name", nullable = false, length = 100)
    private String typeName;


    // Description:
    // Mô tả loại phòng
    //
    // Ví dụ:
    // "Phòng có view biển, có ban công"
    @Size(max = 500)
    @Column(name = "description", length = 500)
    private String description;


    // Max Occupancy:
    // Số người tối đa được ở
    //
    // Ví dụ:
    // Deluxe:
    // maxOccupancy = 2
    //
    // Family:
    // maxOccupancy = 6
    @NotNull
    @Column(name = "max_occupancy", nullable = false)
    private Integer maxOccupancy;



    // Bed Config:
    // Cấu hình giường
    //
    // Ví dụ:
    //
    // "1 King Bed"
    // "2 Queen Beds"
    // "2 Single Beds"
    @Size(max = 100)
    @Column(name = "bed_config", length = 100)
    private String bedConfig;




    // Area Sqm:
    //
    // Area = diện tích
    // Sqm = square meter = mét vuông
    //
    // Ví dụ:
    // 35.50 m2
    //
    // Diện tích phòng
    @Column(name = "area_sqm", precision = 6, scale = 2)
    private BigDecimal areaSqm;

}