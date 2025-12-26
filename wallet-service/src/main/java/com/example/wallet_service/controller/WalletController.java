package com.example.wallet_service.controller;

import java.util.Map;
import java.util.UUID;

import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.wallet_service.request.WalletOperationRequest;
import com.example.wallet_service.service.WalletService;
import com.example.wallte_service.entity.Wallet;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/v1")
public class WalletController {

 private final WalletService service;

 public WalletController(WalletService service) {
     this.service = service;
 }

 @PostMapping("/wallet")
 public ResponseEntity<Map<String, Object>> operate(
         @Valid @RequestBody WalletOperationRequest req) throws BadRequestException {

     Wallet w = service.applyOperation(
             req.getWalletId(),
             req.getOperationType(),
             req.getAmount()
     );

     return ResponseEntity.ok(Map.of(
             "walletId", w.getId(),
             "balance", w.getBalance()
     ));
 }

 @GetMapping("/wallets/{id}")
 public ResponseEntity<Map<String, Object>> get(@PathVariable UUID id) {
     Wallet w = service.get(id);
     return ResponseEntity.ok(Map.of(
             "walletId", w.getId(),
             "balance", w.getBalance()
     ));
 }
}
