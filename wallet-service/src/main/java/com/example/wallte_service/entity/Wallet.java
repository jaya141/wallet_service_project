package com.example.wallte_service.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

//model/Wallet.java
@Entity
@Data
@Table(name = "wallet")
public class Wallet {

 @Id
 private UUID id;

 @Column(nullable = false)
 private long balance;

 // getters/setters
}
