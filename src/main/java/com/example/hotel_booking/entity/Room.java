package com.example.hotel_booking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "rooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "type_id", nullable = false)
    private RoomType type;


    @OneToMany(mappedBy = "room",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<RoomImage> roomImageList = new ArrayList<>();

    @Size(max = 20)
    @NotNull
    @Column(name = "room_number", nullable = false, length = 20)
    private String roomNumber;  //Room Number: số phòng

    @Column(name = "floor")
    private Integer floor;
    // Floor: tầng của phòng

    @NotNull
    @Column(name = "price_per_night", nullable = false, precision = 12, scale = 2)
    private BigDecimal pricePerNight; // Price Per Night: giá phòng mỗi đêm

    // Price Per Night: giá phòng mỗi đêm
    @Column(name = "weekend_price", precision = 12, scale = 2)
    private BigDecimal weekendPrice;
    // Weekend Price: giá phòng vào cuối tuần

    @NotNull
    @Column(name = "max_guests", nullable = false)
    private Integer maxGuests;
    // Max Guests: số lượng khách tối đa được ở trong phòng

    @Size(max = 1000)
    @Column(name = "description", length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(name = "status")
    private RoomStatus status;
    // Status: trạng thái của phòng
    // Ví dụ:
    // AVAILABLE  : đang trống
    // BOOKED     : đã được đặt
    // MAINTENANCE: đang bảo trì

    @NotNull
    @Column(name = "is_available", nullable = false)
    private Boolean isAvailable = false;

    // Is Available: phòng có đang sẵn sàng để đặt không
    // true  -> có thể đặt
    // false -> không thể đặt

    @NotNull
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @NotNull
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;


    public void addImage(RoomImage image){
        roomImageList.add(image);
        image.setRoom(null);
    }

    @PrePersist
    public void PrePersist(){
        Instant now = Instant.now();

        if(createdAt == null){
            createdAt = now;
        }

    }

    @PreUpdate
    public void update(){
        Instant now = Instant.now();
        if(updatedAt == null){
            updatedAt = now;
        }
    }
    public enum RoomStatus{
        AVAILABLE,     // Có thể đặt
        RESERVED,      // Đã có booking
        OCCUPIED,      // Đang có khách
        CLEANING,      // Đang dọn
        MAINTENANCE    // Bảo trì

    }


}


