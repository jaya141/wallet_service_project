package com.example.wallet_service.request;

import java.util.UUID;

import com.example.wallte_service.operationType.OperationType;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

//controller/WalletOperationRequest.java
@Data
public class WalletOperationRequest {

 @NotNull
 private UUID walletId;

 @NotNull
 private OperationType operationType;

 @Min(1)
 private long amount;

 // getters/setters
}
