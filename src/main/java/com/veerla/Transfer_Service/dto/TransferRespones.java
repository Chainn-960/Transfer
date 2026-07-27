package com.veerla.Transfer_Service.dto;

import lombok.Data;

@Data
public class TransferRespones {
     private Long transferId;
    private String message;
    private TransferStatus status;

}