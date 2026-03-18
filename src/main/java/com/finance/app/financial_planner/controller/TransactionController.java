package com.finance.app.financial_planner.controller;

import com.finance.app.financial_planner.dto.ApiResponse;
import com.finance.app.financial_planner.dto.TransactionFilterDTO;
import com.finance.app.financial_planner.dto.TransactionRequestDTO;
import com.finance.app.financial_planner.entity.TransactionType;
import com.finance.app.financial_planner.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping(value = "/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping(value = "/write")
    public ResponseEntity<ApiResponse> write(@RequestBody TransactionRequestDTO requestDTO){
        String uuid = UUID.randomUUID().toString();
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.ok(uuid,transactionService.writeTransaction(uuid,requestDTO)));
    }

    @GetMapping(value = "/list")
    public ResponseEntity<ApiResponse> list(@RequestParam(value = "transactionType", required = false)
                                            TransactionType transactionType,

                                            @RequestParam(value = "startDate", required = false)
                                            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
                                            LocalDate startDate,

                                            @RequestParam(value = "endDate", required = false)
                                            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
                                            LocalDate endDate,

                                            @RequestParam(value = "page", defaultValue = "0")Integer page,
                                            @RequestParam(value = "size", defaultValue = "10")Integer size
                                            ){
        String uuid = UUID.randomUUID().toString();
        TransactionFilterDTO filterDTO = new TransactionFilterDTO();
        filterDTO.setPage(page);
        filterDTO.setSize(size);
        filterDTO.setTransactionType(transactionType);
        filterDTO.setStartDate(startDate);
        filterDTO.setEndDate(endDate);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.ok(uuid,transactionService.listTransaction(uuid,filterDTO)));
    }

    @GetMapping(value = "/summary")
    public ResponseEntity<ApiResponse> summary(@RequestParam(value = "transactionType", required = false)
                                            TransactionType transactionType,

                                            @RequestParam(value = "startDate", required = false)
                                            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
                                            LocalDate startDate,

                                            @RequestParam(value = "endDate", required = false)
                                            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
                                            LocalDate endDate
    ){
        String uuid = UUID.randomUUID().toString();
        TransactionFilterDTO filterDTO = new TransactionFilterDTO();
        filterDTO.setTransactionType(transactionType);
        filterDTO.setStartDate(startDate);
        filterDTO.setEndDate(endDate);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.ok(uuid,transactionService.summary(uuid,filterDTO)));
    }
}
