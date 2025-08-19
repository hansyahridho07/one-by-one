package com.onebyone.shipping.repositories.transaction;

import com.onebyone.shipping.entities.Transaction;
import com.onebyone.shipping.enums.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long>, TransactionRepositoryExtend {
    
    @Modifying
    @Query("update Transaction set status = :status where transactionId = :id")
    void updateStatusTransaction(@Param("status") TransactionStatus status, @Param("id") Long id);
}
