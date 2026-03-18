package com.finance.app.financial_planner.dto;

import com.finance.app.financial_planner.entity.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TransactionFilterDTO {
    private TransactionType transactionType;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer page;
    private Integer size;
}
