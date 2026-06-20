package com.example.hotel_booking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;


@Entity
@Table(name = "reviews")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @Column(name = "cleanliness")
    private Byte cleanliness;

    @Column(name = "service")
    private Byte service;

    @Column(name = "location")
    private Byte location;

    @Column(name = "value")
    private Byte value;

    @Column(name = "rating", precision = 3, scale = 1)
    private BigDecimal rating;

    @Lob
    @Column(name = "comment")
    private String comment;

    @Lob
    @Column(name = "owner_reply")
    private String ownerReply;

    @Column(name = "replied_at")
    private Instant repliedAt;

    @NotNull
    @Column(name = "is_visible", nullable = false)
    private Boolean isVisible = false;

    @NotNull
    @Column(name = "reviewed_at", nullable = false)
    private Instant reviewedAt;

}