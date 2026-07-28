package com.veerla.Transfer_Service.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.veerla.Transfer_Service.client.TransactionClient;
import com.veerla.Transfer_Service.dto.TransactionRequest;
import com.veerla.Transfer_Service.dto.TransferReqest;
import com.veerla.Transfer_Service.dto.TransferRespones;
import com.veerla.Transfer_Service.dto.TransferStatus;
import com.veerla.Transfer_Service.entity.Transfer;
import com.veerla.Transfer_Service.repo.TransferRepo;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class TransferService {
    private final TransferRepo repo;
    private final TransactionClient transactionClient;

    public TransferRespones transfer(TransferReqest reqest) {
        Transfer transfer = new Transfer();
        transfer.setFromAccount(reqest.getFromAccount());
        transfer.setToAccount(reqest.getToAccount());
        transfer.setAmount(reqest.getAmount());
        transfer.setStatus(TransferStatus.SUCCESS);
        transfer.setTransferTime(LocalDateTime.now());
        transfer.setMessage("Transfer Successful");
        repo.save(transfer);

        TransactionRequest transaction = new TransactionRequest();
        transaction.setFromAccount(reqest.getFromAccount());
        transaction.setToAccount(reqest.getToAccount());
        transaction.setAmount(reqest.getAmount());
        transaction.setStatus("SUCCESS");

        transactionClient.saveTransaction(transaction);

        TransferRespones response = new TransferRespones();
        response.setTransferId(transfer.getId());
        response.setMessage("Transfer Successful");
        response.setStatus(TransferStatus.SUCCESS);

        return response;
    }
}
