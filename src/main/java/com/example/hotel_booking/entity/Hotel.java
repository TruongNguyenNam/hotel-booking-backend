package com.example.hotel_booking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "hotels")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private HotelCategory category;

    @OneToMany(mappedBy ="hotel",cascade = CascadeType.ALL,orphanRemoval = true)
    @Builder.Default
    private List<HotelImage> hotelImageList = new ArrayList<>();

    @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Amenity> amenityList = new ArrayList<>();

    @Size(max = 200)
    @NotNull
    @Column(name = "hotel_name", nullable = false, length = 200)
    private String hotelName;

    @Size(max = 500)
    @NotNull
    @Column(name = "address", nullable = false, length = 500)
    private String address;

    @Size(max = 100)
    @Column(name = "ward", length = 100)
    private String ward;

    @Size(max = 100)
    @NotNull
    @Column(name = "district", nullable = false, length = 100)
    private String district;

    @Size(max = 100)
    @NotNull
    @Column(name = "city", nullable = false, length = 100)
    private String city;

    @Column(name = "latitude", precision = 10, scale = 7)
    private BigDecimal latitude;  // chưa cần

    @Column(name = "longitude", precision = 10, scale = 7)
    private BigDecimal longitude; // chưa cần

    @Lob
    @Column(name = "description")
    private String description;

    @Column(name = "check_in_time")
    private LocalTime checkInTime;

    @Column(name = "check_out_time")
    private LocalTime checkOutTime;

//    @NotNull
    @Column(name = "total_rooms")
    private Integer totalRooms;
    // cái này sẽ dựa vào số rooms khi tạo ra biết tổng số room

    @Column(name = "avg_rating")
    @Builder.Default
    private Float avgRating = 0f;  // điểm đánh giá trung bình

    @Column(name = "total_reviews")
    @Builder.Default
    private Integer totalReviews = 0; // tổng số lượng review

//    @Size(max = 20)
//    @Column(name = "status", nullable = false, length = 20)
//    private String status;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(name = "status")
    private HotelStatus status = HotelStatus.PENDING; // mặc định để pending

    @Builder.Default
    @Column(name = "is_featured", nullable = false)
    private Boolean isFeatured = false;

    @NotNull
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @NotNull
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public enum HotelStatus {
        PENDING,
        ACTIVE,
        INACTIVE,
        REJECTED
    }

    public void addImage(HotelImage image) {
        hotelImageList.add(image);
        image.setHotel(this);
    }

    public void deleteImage(HotelImage image){
        hotelImageList.remove(image);
        image.setHotel(null);
    }

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();

        if (createdAt == null)
            createdAt = now;
        updatedAt = now;

        if (status == null) status = HotelStatus.PENDING;
        if (isFeatured == null) isFeatured = false;
        if (totalRooms == null) totalRooms = 0;
        if (avgRating == null) avgRating = 0f;
        if (totalReviews == null) totalReviews = 0;
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = Instant.now();
    }

}

