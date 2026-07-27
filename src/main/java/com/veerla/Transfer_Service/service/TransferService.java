package com.veerla.Transfer_Service.service;

import java.time.LocalDateTime;

import javax.swing.TransferHandler;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.veerla.Transfer_Service.client.TransactionClient;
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
   // private final AccountService accountService;

    // public @Nullable Object transfer(TransferReqest reqest) {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'transfer'");
    // }

    public TransferRespones transfer(TransferRequest request){

        Transfer transfer = new Transfer();
        
        transfer.setFromAccount(request.getFromAccount);
        transfer.setToAccount(request.getToAccount );
         transfer.setAmount(request.getAmount());
        transfer.setStatus(TransferStatus.SUCCESS);
        transfer.setTransferTime(LocalDateTime.now());
           repository.save(transfer);


           TransactionRequest transaction = new TransactionRequest();

        transaction.setFromAccount(request.getFromAccount());
        transaction.setToAccount(request.getToAccount());
        transaction.setAmount(request.getAmount());
        transaction.setStatus("SUCCESS");

        transactionClient.saveTransaction(transaction);

        TransferResponse response = new TransferResponse();

        response.setTransferId(transfer.getId());
        response.setMessage("Transfer Successful");
        response.setStatus(TransferStatus.SUCCESS);

        return response;

    }
    
}