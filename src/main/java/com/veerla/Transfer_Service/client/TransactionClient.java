package com.veerla.Transfer_Service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name ="transaction-service",url ="${transaction.service.url}")
public interface TransactionClient {
    @PostMapping("/api/transactions")
  void saveTransaction(TransactionRequest request);

}
