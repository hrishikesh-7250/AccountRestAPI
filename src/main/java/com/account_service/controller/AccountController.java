package com.account_service.controller;

import com.account_service.entity.Account;
import com.account_service.entity.Transactions;
import com.account_service.service.AccountService;
import jakarta.transaction.Transaction;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@Validated

public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<Account> createAccount(@Valid @RequestBody Account account)
    {
        Account account1=accountService.createAccount(account);
        return ResponseEntity.status(HttpStatus.CREATED).body(account1);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccount(@PathVariable Long id)
    {
        return ResponseEntity.ok(accountService.getAccount(id));
    }

    @PostMapping("/{id}/deposit")
    public ResponseEntity<Transactions> deposit(@PathVariable Long id,@RequestParam BigDecimal account)
    {
        return ResponseEntity.ok(accountService.deposit(id, account));
    }

    @PostMapping("{id}/withdraw")
    public ResponseEntity<Transactions> withdraw(@PathVariable Long id,@RequestParam BigDecimal account)
    {
        return ResponseEntity.ok(accountService.withdraw(id, account));
    }
    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestParam Long fromAccountId,
                                           @RequestParam Long toAccountId,
                                           @RequestParam @DecimalMin("0.0") BigDecimal amount){
        accountService.transfer(fromAccountId,toAccountId,amount);
        return ResponseEntity.ok("Transfer Successful");
    }

    @GetMapping("/transactions/{accountId}")
    public ResponseEntity<List<Transaction>> getTransactions(@PathVariable Long accountId){
//        

        return ResponseEntity.ok(accountService.getTransactions(accountId));
    }
}
