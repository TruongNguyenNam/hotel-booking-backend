package com.example.hotel_booking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "amenity_types")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AmenityType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 100)
    @NotNull
    @Column(name = "type_name", nullable = false, length = 100)
    private String typeName;

    @Size(max = 100)
    @Column(name = "icon", length = 100)
    private String icon;

}