package com.finance.app.financial_planner.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse {
    private Integer status;
    private String message;
    private Object data;
    private String uuid;

    public static ApiResponse ok(String uuid,Object data){
        return ApiResponse.builder()
                .uuid(uuid)
                .status(HttpStatus.OK.value())
                .message("successfully")
                .data(data)
                .build();
    }

    public static ApiResponse failed(String message, Integer status, String uuid){
        return ApiResponse.builder()
                .status(status)
                .message(message)
                .data(null)
                .uuid(uuid)
                .build();
    }
}
