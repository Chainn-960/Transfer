package com.veerla.Transfer_Service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.veerla.Transfer_Service.dto.TransactionRequest;

@FeignClient(name = "TRANSACTION-SERVICE", path = "/transactions/service/url")
public interface TransactionClient {

    @PostMapping("/user")
    void saveTransaction(@RequestBody TransactionRequest request);
}
