package com.veerla.Transfer_Service.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.veerla.Transfer_Service.entity.Transfer;

public interface TransferRepo  extends JpaRepository<Transfer, Long>{
    
}