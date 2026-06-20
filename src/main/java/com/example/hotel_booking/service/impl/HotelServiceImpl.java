package com.example.hotel_booking.service.impl;


import com.example.hotel_booking.dto.request.hotel.HotelRequest;
import com.example.hotel_booking.dto.request.hotel.HotelUpdateRequest;
import com.example.hotel_booking.dto.response.hotel.HotelDetailResponse;
import com.example.hotel_booking.dto.response.hotel.HotelResponse;
import com.example.hotel_booking.entity.*;
import com.example.hotel_booking.mapper.HotelCategoryMapper;
import com.example.hotel_booking.mapper.HotelMapper;
import com.example.hotel_booking.repository.*;
import com.example.hotel_booking.service.CloudinaryService;
import com.example.hotel_booking.service.HotelService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;

    private final HotelImageRepository hotelImageRepository;

    private final HotelCategoryRepository hotelCategoryRepository;

    private final CloudinaryService cloudinaryService;

    private final AmenityRepository amenityRepository;

    private final AmenityTypeRepository amenityTypeRepository;

    private final HotelMapper hotelMapper;


    @Override
    public List<HotelResponse> getAll() {
      return  hotelRepository.findAll().stream().
              map(hotelMapper::toResponse).toList();
    }

    @Override
    public HotelDetailResponse findById(Integer id) {
        Hotel hotel = hotelRepository.findById(id).orElseThrow(() ->
                new IllegalArgumentException("hotel not found" + id));
        return hotelMapper.MapToResponse(hotel);
    }

    @Override
    @Transactional
    public void createHotel(HotelRequest request, List<MultipartFile> images) {
        HotelCategory category = hotelCategoryRepository
                .findById(request.categoryId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Category not found: " + request.categoryId()
                        ));
        User currentUser = (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
        log.info("thông tin:.."+ currentUser);

        Hotel hotel = hotelMapper.toEntity(request);
        hotel.setCategory(category);
        hotel.setOwner(currentUser);

        for (int i = 0; i < images.size(); i++) {

            String imageUrl = cloudinaryService.uploadFile(images.get(i));

            HotelImage hotelImage = HotelImage.builder()
                    .imageUrl(imageUrl)
                    .sortOrder(i + 1)
                    .isPrimary(i == 0)
                    .uploadedAt(Instant.now())
                    .build();

            hotel.addImage(hotelImage);
        }
        hotelRepository.save(hotel);

    }

    @Override
    @Transactional
    public void updateHotel(Integer id, HotelUpdateRequest request, List<MultipartFile> images) {
        Hotel hotel = hotelRepository.findById(id).orElseThrow(
                () ->  new IllegalArgumentException("hotel is not found" + id)
        );

        hotelMapper.updateHotel(request,hotel);
        HotelCategory category = hotelCategoryRepository
                .findById(request.categoryId())
                .orElseThrow();
        User currentUser = (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
        log.info("thông tin:.."+ currentUser);

        hotel.setCategory(category);
        hotel.setOwner(currentUser);
        boolean removePrimary = false;

        if(request.removeImageIds() != null){

            removePrimary = hotel.getHotelImageList()
                    .stream()
                    .anyMatch(image ->
                            request.removeImageIds()
                                    .contains(image.getId())
                                    &&
                                    image.getIsPrimary()
                    );

            hotel.getHotelImageList()
                    .removeIf(image ->
                            request.removeImageIds()
                                    .contains(image.getId())
                    );
        }


        if(images != null && !images.isEmpty()){

            for(int i = 0; i < images.size(); i++){

                String url =
                        cloudinaryService.uploadFile(images.get(i));


                HotelImage hotelImage = HotelImage.builder()
                        .imageUrl(url)
                        .sortOrder(
                                hotel.getHotelImageList().size()+1
                        )
                        .isPrimary(
                                removePrimary && i == 0
                        )
                        .uploadedAt(Instant.now())
                        .build();


                hotel.addImage(hotelImage);
            }
        }
        hotelRepository.save(hotel);


    }


}
