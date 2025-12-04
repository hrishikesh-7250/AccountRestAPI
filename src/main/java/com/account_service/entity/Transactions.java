package com.account_service.entity;

import jakarta.persistence.*;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Validated
public class Transactions {

@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

   @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;
   private BigDecimal amount;
   private String type;
   private LocalDateTime timestamp=LocalDateTime.now();

    public Transactions() {
    }

    public Transactions(Long id, Account account, BigDecimal amount, String type, LocalDateTime timestamp) {
        this.id = id;
        this.account = account;
        this.amount = amount;
        this.type = type;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
