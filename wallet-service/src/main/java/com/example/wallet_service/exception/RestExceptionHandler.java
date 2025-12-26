package com.example.wallet_service.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class RestExceptionHandler {

 @ExceptionHandler(MethodArgumentNotValidException.class)
 @ResponseStatus(HttpStatus.BAD_REQUEST)
 public Map<String, Object> handleValidation(Exception ex) {
     return Map.of("error", "INVALID_REQUEST");
 }

 @ExceptionHandler(WalletNotFoundException.class)
 @ResponseStatus(HttpStatus.NOT_FOUND)
 public Map<String, Object> notFound(Exception ex) {
     return Map.of("error", "WALLET_NOT_FOUND");
 }

 @ExceptionHandler(InsufficientFundsException.class)
 @ResponseStatus(HttpStatus.CONFLICT)
 public Map<String, Object> insufficient(Exception ex) {
     return Map.of("error", "INSUFFICIENT_FUNDS");
 }

 @ExceptionHandler(Exception.class)
 @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
 public Map<String, Object> fallback(Exception ex) {
     return Map.of("error", "INTERNAL_ERROR");
 }
}
