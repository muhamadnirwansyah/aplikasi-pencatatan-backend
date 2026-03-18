package com.finance.app.financial_planner.controller;

import com.finance.app.financial_planner.dto.ApiResponse;
import com.finance.app.financial_planner.exception.UnAuthorizeException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class CustomErrorController {

    @ExceptionHandler(UnAuthorizeException.class)
    public ResponseEntity<ApiResponse> handleErrorUnAuthorize(UnAuthorizeException unAuthorizeException){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED.value())
                .body(ApiResponse.failed(unAuthorizeException.getMessage(),
                        unAuthorizeException.getStatus(), unAuthorizeException.getUuid()));
    }
}
