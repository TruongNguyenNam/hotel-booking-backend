package com.example.hotel_booking.controller.owner;

import com.example.hotel_booking.common.ApiResponse;
import com.example.hotel_booking.common.BaseController;
import com.example.hotel_booking.dto.request.category.HotelCategoryRequest;
import com.example.hotel_booking.dto.response.category.HotelCategoryResponse;
import com.example.hotel_booking.service.HotelCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/hotel_category")
@RequiredArgsConstructor
@Validated
public class HotelCategoryController extends BaseController {

    private final HotelCategoryService hotelCategoryService;


    @GetMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<HotelCategoryResponse>>> getAll() {
        return ResponseEntity.ok(
                createSuccessResponse(hotelCategoryService.getAll())
        );
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<HotelCategoryResponse>>
            createHotelCategory(@RequestBody HotelCategoryRequest categoryRequest){
        HotelCategoryResponse createdCategory = hotelCategoryService.create(categoryRequest);
        return new ResponseEntity<>(createSuccessResponse(createdCategory),HttpStatus.CREATED);
    }

}
