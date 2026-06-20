package com.example.hotel_booking.common;

public abstract class BaseController {

    protected <T> ApiResponse<T> createSuccessResponse(T data) {
        return ApiResponse.success(data);
    }


    protected <T> ApiResponse<T> findAllSuccessResponse(T data, String message) {
        return ApiResponse.successListDataMessages(
                200,
                message,
                data
        );
    }

    protected <T> ApiResponse<T> created(T data) {
        return ApiResponse.successListDataMessages(
                1001,
                "Created successfully",
                data
        );
    }


    protected <T> ApiResponse<T> updated(T data) {
        return ApiResponse.successListDataMessages(
                1002,
                "Updated successfully",
                data
        );
    }


    protected <T> ApiResponse<T> deleted() {
        return ApiResponse.successListDataMessages(
                1003,
                "Deleted successfully",
                null
        );
    }


    protected <T> ApiResponse<T> findAll(T data) {
        return ApiResponse.successListDataMessages(
                200,
                "Get list data successfully",
                data
        );
    }


    protected <T> ApiResponse<T> findById(T data) {
        return ApiResponse.successListDataMessages(
                200,
                "Get detail successfully",
                data
        );
    }


    protected <T> ApiResponse<T> error(int code, String message) {
        return ApiResponse.error(
                code,
                message
        );
    }

}