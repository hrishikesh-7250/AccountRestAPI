package com.account_service.service;

import com.account_service.Repository.AccountRepository;
import com.account_service.Repository.TransactionsRepository;
import com.account_service.entity.Account;
import com.account_service.entity.Transactions;
import jakarta.persistence.Cacheable;
import jakarta.transaction.Transaction;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;


@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionsRepository transactionRepository;

    public AccountService(AccountRepository accountRepository, TransactionsRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }




    private static final Logger logger = (Logger) LoggerFactory.getLogger(AccountService.class);

    @Transactional
    public Account createAccount(Account account) {
        account.setBalance(account.getBalance() != null ? account.getBalance() : BigDecimal.ZERO);

        // Ensure unique 12-digit account number
        String accNum;
        do {
            accNum = String.valueOf(100000000000L + (long)(Math.random() * 899999999999L));
        } while (accountRepository.existsByAccountNumber(accNum));
        account.setAccountNumber(accNum);

        Account savedAccount = accountRepository.save(account);
        logger.info("Created new account {} for holder {}", savedAccount.getAccountNumber(), savedAccount.getHolderName());
        return savedAccount;
    }


    public Account getAccount(Long id) {
        logger.debug("Fetching account with ID {}", id);
        return accountRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Account with ID {} not found", id);
                    return new RuntimeException("Account not found");
                });
    }

    @Transactional
    public Transactions deposit(Long accountId, BigDecimal amount) {
        logger.info("Depositing {} to account {}", amount, accountId);
        Account account = getAccount(accountId);
        account.setBalance(account.getBalance().add(amount));

        Transactions transaction = new Transactions();
        transaction.setAccount(account);
        transaction.setAmount(amount);
        transaction.setType("DEPOSIT");

        transactionRepository.save(transaction);
        accountRepository.save(account);
        logger.info("Deposit successful. New balance: {}", account.getBalance());
        return transaction;
    }

    @Transactional
    public Transactions withdraw(Long accountId, BigDecimal amount) {
        logger.info("Withdrawing {} from account {}", amount, accountId);
        Account account = getAccount(accountId);
        if (account.getBalance().compareTo(amount) < 0) {
            logger.error("Insufficient balance for account {}", accountId);
            throw new RuntimeException("Insufficient balance");
        }
        account.setBalance(account.getBalance().subtract(amount));

        Transactions transaction = new Transactions();
        transaction.setAccount(account);
        transaction.setAmount(amount);
        transaction.setType("WITHDRAW");

        transactionRepository.save(transaction);
        accountRepository.save(account);
        logger.info("Withdrawal successful. New balance: {}", account.getBalance());
        return transaction;
    }

    @Transactional
    public void transfer(Long fromId, Long toId, BigDecimal amount) {
        logger.info("Transferring {} from account {} to account {}", amount, fromId, toId);
        withdraw(fromId, amount);
        deposit(toId, amount);
        logger.info("Transfer successful");
    }

    public List<Transaction> getTransactions(Long accountId) {
        logger.debug("Fetching transactions for account {}", accountId);
      return transactionRepository.findByAccountId(accountId);


    }
}
