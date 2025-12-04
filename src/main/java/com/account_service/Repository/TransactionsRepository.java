package com.account_service.Repository;

import com.account_service.entity.Transactions;
import jakarta.transaction.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionsRepository extends JpaRepository<Transactions,Long> {

    List<Transaction> findByAccountId(Long accountId);
}
