package com.veerla.Transfer_Service.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TransferReqest {

    @NotBlank
    private String fromAccount;

    @NotBlank
    private String toAccount;

    @DecimalMin("1.00")
    private BigDecimal amount;
    
}