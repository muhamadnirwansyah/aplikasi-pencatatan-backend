package com.finance.app.financial_planner.repository;

import com.finance.app.financial_planner.entity.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transactions,Long>,
        JpaSpecificationExecutor<Transactions> {

    @Query(value = """
            SELECT t.transactionType, SUM(t.amount) FROM Transactions t
            WHERE t.users.id=:userId AND t.createdAt BETWEEN :startDate AND :endDate
            GROUP BY t.transactionType
            ORDER BY MAX(t.submittedDate) DESC
            """)
    List<Object[]> getSummary(@Param("userId")Long userId,
                              @Param("startDate")LocalDateTime startDate,
                              @Param("endDate")LocalDateTime endDate);
}
