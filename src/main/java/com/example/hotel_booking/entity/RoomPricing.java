package com.example.hotel_booking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
@Table(name = "room_pricing")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomPricing {
    // ID: mã định danh của bảng giá
    // Mỗi bản ghi giá có một ID riêng
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    // Room: phòng áp dụng mức giá này
    //
    // Ví dụ:
    //
    // Room 101
    //      |
    //      +--- 20/06/2026 : 500.000
    //      |
    //      +--- 21/06/2026 : 700.000
    //
    // Một phòng có nhiều giá theo ngày
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;


    // Price Date:
    // Ngày áp dụng giá
    //
    // Ví dụ:
    // 2026-06-20
    //
    // Nghĩa là:
    // Ngày này phòng có giá bao nhiêu
    @NotNull
    @Column(name = "price_date", nullable = false)
    private LocalDate priceDate;


    // Price:
    // Giá phòng trong ngày đó
    //
    // Ví dụ:
    // 500000
    //
    // Không dùng Double vì tiền nên dùng BigDecimal
    @NotNull
    @Column(name = "price", nullable = false, precision = 12, scale = 2)
    private BigDecimal price;


    // Note:
    // Ghi chú về giá
    //
    // Ví dụ:
    // "Giá lễ 30/4"
    // "Giá cuối tuần"
    // "Giá khuyến mãi"
    @Size(max = 200)
    @Column(name = "note", length = 200)
    private String note;

}