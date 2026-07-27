package com.veerla.Transfer_Service.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class TransactionRequest {
    private String fromAccount;

    private String toAccount;

    private BigDecimal amount;

    private String status;
}