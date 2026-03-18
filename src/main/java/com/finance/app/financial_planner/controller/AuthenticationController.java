package com.finance.app.financial_planner.controller;

import com.finance.app.financial_planner.dto.ApiResponse;
import com.finance.app.financial_planner.dto.LoginRequestDTO;
import com.finance.app.financial_planner.dto.RegisterUsersRequestDTO;
import com.finance.app.financial_planner.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping(value = "/api/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @PostMapping(value = "/login")
    public ResponseEntity<ApiResponse> login(@RequestBody LoginRequestDTO requestDTO){
        String uuid = UUID.randomUUID().toString();
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.ok(uuid, authenticationService.login(uuid, requestDTO)));
    }

    @PostMapping(value = "/register")
    public ResponseEntity<ApiResponse> register(@RequestBody RegisterUsersRequestDTO requestDTO){
        String uuid = UUID.randomUUID().toString();
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.ok(uuid, authenticationService.register(uuid, requestDTO)));
    }
}
