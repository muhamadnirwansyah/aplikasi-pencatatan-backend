package com.finance.app.financial_planner.service;

import com.finance.app.financial_planner.dto.TransactionFilterDTO;
import com.finance.app.financial_planner.entity.Transactions;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class TransactionFilterService {

    private final LogService logService;

    public Specification<Transactions> filter(String uuid, TransactionFilterDTO filter, Long userId) {
        logService.traceLog(uuid, "filter by user ID : "+userId, filter);
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (filter.getTransactionType() != null) {
                predicates.add(
                        cb.equal(
                                root.get("transactionType"),
                                filter.getTransactionType()
                        )
                );
            }
            if (userId != null) {
                predicates.add(
                        cb.equal(
                                root.get("users").get("id"),
                                userId
                        )
                );
            }
            if (filter.getStartDate() != null && filter.getEndDate() != null) {
                LocalDateTime startDate = filter.getStartDate().atStartOfDay();
                LocalDateTime endDate = filter.getEndDate().atTime(LocalTime.MAX);
                predicates.add(
                        cb.between(
                                root.get("createdAt"),
                                startDate,
                                endDate
                        )
                );
            }
            if (filter.getStartDate() != null && filter.getEndDate() == null) {
                LocalDateTime startDate = filter.getStartDate().atStartOfDay();
                predicates.add(
                        cb.greaterThanOrEqualTo(
                                root.get("createdAt"),
                                startDate
                        )
                );
            }
            if (filter.getStartDate() == null && filter.getEndDate() != null) {
                LocalDateTime endDate = filter.getEndDate().atTime(LocalTime.MAX);
                predicates.add(
                        cb.lessThanOrEqualTo(
                                root.get("createdAt"),
                                endDate
                        )
                );
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
