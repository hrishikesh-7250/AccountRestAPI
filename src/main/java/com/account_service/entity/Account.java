package com.account_service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "accounts")
@Validated
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true,length = 12)
    private String accountNumber;

    @NotBlank(message = "Account holder name is required")
    private String holderName;

    @NotBlank
    private String accountType;

    @DecimalMin(value = "0.0",message = "Initial balance must")
    private BigDecimal balance;

    @OneToMany(mappedBy = "account",cascade = CascadeType.ALL)
    private List<Transactions> transactions;

    @PrePersist
    public void generateAccountNumber(){
        if (this.accountNumber==null)
        {
            this.accountNumber=String.valueOf(100000000000L + (long)(Math.random() * 899999999999L));
        }
    }

    public Account() {
    }

    public Account(Long id, String accountNumber, String holderName, String accountType, BigDecimal balance, List<Transactions> transactions) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.accountType = accountType;
        this.balance = balance;
        this.transactions = transactions;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public @NotBlank(message = "Account holder name is required") String getHolderName() {
        return holderName;
    }

    public void setHolderName(@NotBlank(message = "Account holder name is required") String holderName) {
        this.holderName = holderName;
    }

    public @NotBlank String getAccountType() {
        return accountType;
    }

    public void setAccountType(@NotBlank String accountType) {
        this.accountType = accountType;
    }

    public @DecimalMin(value = "0.0", message = "Initial balance must") BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(@DecimalMin(value = "0.0", message = "Initial balance must") BigDecimal balance) {
        this.balance = balance;
    }

    public List<Transactions> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transactions> transactions) {
        this.transactions = transactions;
    }
}
