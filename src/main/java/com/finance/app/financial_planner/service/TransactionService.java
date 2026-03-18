package com.finance.app.financial_planner.service;

import com.finance.app.financial_planner.dto.TransactionFilterDTO;
import com.finance.app.financial_planner.dto.TransactionRequestDTO;
import com.finance.app.financial_planner.dto.TransactionResponseDTO;
import com.finance.app.financial_planner.dto.TransactionSummaryResponseDTO;
import com.finance.app.financial_planner.entity.TransactionType;
import com.finance.app.financial_planner.entity.Transactions;
import com.finance.app.financial_planner.entity.Users;
import com.finance.app.financial_planner.exception.UnAuthorizeException;
import com.finance.app.financial_planner.repository.TransactionRepository;
import com.finance.app.financial_planner.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;


@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final LogService logService;
    private final UsersRepository usersRepository;
    private final TransactionFilterService transactionFilterService;

    public Page<TransactionResponseDTO> listTransaction(String uuid, TransactionFilterDTO requestFilterDTO){
        logService.traceLog(uuid, "listTransaction", requestFilterDTO);

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Users currentUser = getUsers(uuid, username);
        Specification<Transactions> transactionFilter = transactionFilterService.filter(uuid,requestFilterDTO,currentUser.getId());
        Integer page = requestFilterDTO.getPage();
        Integer size = requestFilterDTO.getSize();
        return transactionRepository
                .findAll(transactionFilter, PageRequest.of(page, size))
                .map(transactions -> getTransactionResponse(transactions, currentUser));
    }

    public TransactionSummaryResponseDTO summary(String uuid, TransactionFilterDTO requestFilterDTO){
        logService.traceLog(uuid, "summary", requestFilterDTO);
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users currentUser = getUsers(uuid, username);
        LocalDateTime startDate = requestFilterDTO.getStartDate().atStartOfDay();
        LocalDateTime endDate = requestFilterDTO.getEndDate().atTime(LocalTime.MAX);
        List<Object[]> results = transactionRepository.getSummary(currentUser.getId(),startDate,endDate);
        BigDecimal income = BigDecimal.ZERO;
        BigDecimal expense = BigDecimal.ZERO;
        for (Object[] objectRow : results){
            TransactionType transactionType = (TransactionType) objectRow[0];
            BigDecimal total = (BigDecimal) objectRow[1];
            if (transactionType == TransactionType.EXPENSE){
                expense = total;
            }else if (transactionType == TransactionType.INCOME){
                income = total;
            }
        }
        return new TransactionSummaryResponseDTO(income, expense);
    }

    private TransactionResponseDTO getTransactionResponse(Transactions transactions, Users currentUser){
        return TransactionResponseDTO.builder()
                .id(transactions.getId())
                .transactionDate(transactions.getCreatedAt())
                .transactionType(transactions.getTransactionType().name())
                .description(transactions.getDescription())
                .amount(transactions.getAmount())
                .fullName(currentUser.getFullName())
                .build();
    }

    public TransactionResponseDTO writeTransaction(String uuid, TransactionRequestDTO requestDTO){
        logService.traceLog(uuid, "writeTransaction", requestDTO);

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Users currentUser = getUsers(uuid, username);

        Transactions transactions = new Transactions();
        transactions.setTransactionType(requestDTO.getTransactionType());
        transactions.setAmount(requestDTO.getAmount());
        transactions.setCreatedAt(requestDTO.getTransactionDate());
        transactions.setDescription(requestDTO.getDescription());
        transactions.setUsers(currentUser);
        transactions.setSubmittedDate(LocalDateTime.now());
        Transactions saved = transactionRepository.save(transactions);
        logService.traceLog(uuid, "writeTransaction - Response", saved);
        return new TransactionResponseDTO(saved.getId(),saved.getTransactionType().name(),
                saved.getAmount(),saved.getDescription(),saved.getCreatedAt(),username);
    }

    private Users getUsers(String uuid, String username){
        return usersRepository.findByUsername(username)
                .orElseThrow(() -> new UnAuthorizeException(uuid, "getUsers", HttpStatus.UNAUTHORIZED.value()));
    }
}
