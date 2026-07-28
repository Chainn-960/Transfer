package com.veerla.Transfer_Service.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.veerla.Transfer_Service.dto.TransferReqest;
import com.veerla.Transfer_Service.dto.TransferRespones;
//import com.veerla.Transfer_Service.entity.Transfer;
import com.veerla.Transfer_Service.service.TransferService;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService service;

    @PostMapping
    public ResponseEntity<TransferRespones> transfer(@Valid @RequestBody TransferReqest reqest){
        return ResponseEntity.ok(service.transfer(reqest));
    }
}