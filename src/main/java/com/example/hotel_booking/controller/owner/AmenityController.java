package com.example.hotel_booking.controller.owner;

import com.example.hotel_booking.common.ApiResponse;
import com.example.hotel_booking.common.BaseController;
import com.example.hotel_booking.dto.request.amenity.AmenityRequest;
import com.example.hotel_booking.dto.response.amenity.AmenityResponse;
import com.example.hotel_booking.entity.Amenity;
import com.example.hotel_booking.service.AmenityService;
import com.example.hotel_booking.service.AmenityTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/amenity")
@RequiredArgsConstructor
@Validated
public class AmenityController extends BaseController {

    private final AmenityService amenityService;

    @GetMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<AmenityResponse>>> findAllAmenity(){
        List<AmenityResponse> amenityResponseList = amenityService.finAll();
        return ResponseEntity.ok(
                findAllSuccessResponse(
                        amenityResponseList,
                        "Lấy danh sách tiện nghi  thành công"
                )
        );
    }


    @PostMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<AmenityResponse>> createAmenity(@RequestBody AmenityRequest request){
        AmenityResponse response = amenityService.create(request);
        return new ResponseEntity<>(createSuccessResponse(response), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<AmenityResponse>> findById(@PathVariable(name = "id") Integer id){
        AmenityResponse response = amenityService.findById(id);
        return ResponseEntity.ok(
                findAllSuccessResponse(
                        response,
                        "tìm thấy được amenityID thành công"
                )
        );
    }

}
