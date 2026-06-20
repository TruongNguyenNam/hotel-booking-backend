package com.example.hotel_booking.controller.owner;

import com.example.hotel_booking.common.ApiResponse;
import com.example.hotel_booking.common.BaseController;
import com.example.hotel_booking.dto.request.hotel.HotelRequest;
import com.example.hotel_booking.dto.request.hotel.HotelUpdateRequest;
import com.example.hotel_booking.dto.response.category.HotelCategoryResponse;
import com.example.hotel_booking.dto.response.hotel.HotelDetailResponse;
import com.example.hotel_booking.dto.response.hotel.HotelResponse;
import com.example.hotel_booking.entity.Hotel;
import com.example.hotel_booking.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@RestController
@RequestMapping("/api/v1/hotel")
@RequiredArgsConstructor
@Validated
public class HotelController extends BaseController {

    private final HotelService hotelService;

    private final ObjectMapper objectMapper;

    @GetMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<HotelResponse>>> findAll() {
        List<HotelResponse> hotels = hotelService.getAll();
        return ResponseEntity.ok(
                findAllSuccessResponse(
                        hotels,
                        "Lấy danh sách khách sạn thành công"
                )
        );
    }
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<ApiResponse<HotelDetailResponse>> findAll(@PathVariable(name = "id") Integer id) {
        HotelDetailResponse hotels = hotelService.findById(id);
        return ResponseEntity.ok(
                findAllSuccessResponse(
                        hotels,
                        "Lấy chi tiết khách sạn thành công"
                )
        );
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<?> createHotel(
            @RequestPart("hotel") String hotelJson,
            @RequestPart(value = "images", required = false) List<MultipartFile> images
    ) {
        HotelRequest request = objectMapper.readValue(hotelJson, HotelRequest.class);

        hotelService.createHotel(request, images);
                return ResponseEntity.ok(
                createSuccessResponse("Tạo khách sạn thành công")
        );
    }


    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('OWNER','ADMIN')")
    public ApiResponse<String> updateHotel(
            @PathVariable Integer id,
            @RequestPart("hotel") String hotelJson,
            @RequestPart(value = "images", required = false)
            List<MultipartFile> images
    )  {
        HotelUpdateRequest request =
                objectMapper.readValue(
                        hotelJson,
                        HotelUpdateRequest.class
                );
        hotelService.updateHotel(
                id,
                request,
                images
        );


        return updated("Cập nhật khách sạn thành công");
    }

}
