package com.example.hotel_booking.controller.owner;

import com.example.hotel_booking.common.ApiResponse;
import com.example.hotel_booking.common.BaseController;
import com.example.hotel_booking.dto.request.amenity.AmenityRequest;
import com.example.hotel_booking.dto.request.amenity_type.AmenityTypeRequest;
import com.example.hotel_booking.dto.response.amenity.AmenityResponse;
import com.example.hotel_booking.dto.response.amenity_type.AmenityTypeResponse;
import com.example.hotel_booking.entity.AmenityType;
import com.example.hotel_booking.repository.AmenityTypeRepository;
import com.example.hotel_booking.service.AmenityTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/amenity_type")
@RequiredArgsConstructor
@Validated
public class AmenityTypeController extends BaseController {

    private final AmenityTypeService amenityTypeService;

    @GetMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<AmenityTypeResponse>>> findAllAmenity(){
        List<AmenityTypeResponse> amenityTypeResponseList = amenityTypeService.finAll();
        return ResponseEntity.ok(
                findAllSuccessResponse(
                        amenityTypeResponseList,
                        "Lấy danh sách loại tiện nghi  thành công"
                )
        );
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<AmenityTypeResponse>> createAmenity(@RequestBody AmenityTypeRequest request){
        AmenityTypeResponse response = amenityTypeService.create(request);
        return new ResponseEntity<>(createSuccessResponse(response), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<AmenityTypeResponse>> findById(@PathVariable(name = "id") Integer id){
        AmenityTypeResponse response = amenityTypeService.findById(id);
        return ResponseEntity.ok(
                findAllSuccessResponse(
                        response,
                        "tìm thấy được amenityID thành công"
                )
        );
    }

}
