package com.example.wallet_service.service;

import java.util.UUID;

import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.wallet_service.exception.InsufficientFundsException;
import com.example.wallet_service.exception.WalletNotFoundException;
import com.example.wallet_service.repository.WalletRepository;
import com.example.wallte_service.entity.Wallet;
import com.example.wallte_service.operationType.OperationType;

@Service
public class WalletService {

    private final WalletRepository repo;

    public WalletService(WalletRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Wallet applyOperation(UUID walletId, OperationType type, long amount) throws BadRequestException {
        Wallet wallet = repo.findForUpdate(walletId)
                .orElseThrow(() -> new WalletNotFoundException(walletId));

        if (amount <= 0)
            throw new BadRequestException("Amount must be positive");

        switch (type) {
            case DEPOSIT -> wallet.setBalance(wallet.getBalance() + amount);
            case WITHDRAW -> {
                if (wallet.getBalance() < amount)
                    throw new InsufficientFundsException(walletId);
                wallet.setBalance(wallet.getBalance() - amount);
            }
        }
        return wallet;
    }

    @Transactional(readOnly = true)
    public Wallet get(UUID walletId) {
        return repo.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException(walletId));
    }
}