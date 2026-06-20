package com.example.hotel_booking.mapper;

import com.example.hotel_booking.dto.request.hotel.HotelRequest;
import com.example.hotel_booking.dto.request.hotel.HotelUpdateRequest;
import com.example.hotel_booking.dto.response.hotel.HotelDetailResponse;
import com.example.hotel_booking.dto.response.hotel.HotelResponse;
import com.example.hotel_booking.entity.Hotel;
import com.example.hotel_booking.entity.HotelImage;
import org.mapstruct.*;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface HotelMapper {

    @Mapping(target = "ownerId", source = "owner.id")
    @Mapping(target = "ownerName", source = "owner.fullName")
    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "categoryName", source = "category.categoryName")
    @Mapping(target = "thumbnail", expression = "java(getThumbnail(hotel))")
    HotelResponse toResponse(Hotel hotel);

    default String getThumbnail(Hotel hotel) {
        if (hotel.getHotelImageList() == null) {
            return null;
        }
        return hotel.getHotelImageList()
                .stream()
                .filter(image -> Boolean.TRUE.equals(image.getIsPrimary()))
                .map(HotelImage::getImageUrl)
                .findFirst()
                .orElse(null);
    }

    @Mapping(target = "ownerId", source = "owner.id")
    @Mapping(target = "ownerName", source = "owner.fullName")
    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "categoryName", source = "category.categoryName")
    @Mapping(target = "thumbnail", expression = "java(getThumbnail(hotel))")
    @Mapping(target = "images", expression = "java(getImages(hotel))")
    HotelDetailResponse MapToResponse(Hotel hotel);
    default List<String> getImages(Hotel hotel) {
        if (hotel.getHotelImageList() == null) {
            return Collections.emptyList();
        }

        return hotel.getHotelImageList()
                .stream()
                .sorted(
                        Comparator.comparing(
                                HotelImage::getSortOrder,
                                Comparator.nullsLast(Integer::compareTo)
                        )
                )
                .map(HotelImage::getImageUrl)
                .toList();
    }

    @Mapping(target = "category.id", ignore = true)
    Hotel toEntity(HotelRequest hotelRequest);


    @BeanMapping(nullValuePropertyMappingStrategy =
            NullValuePropertyMappingStrategy.IGNORE)
    void updateHotel(
            HotelUpdateRequest request,
            @MappingTarget Hotel hotel
    );


}
