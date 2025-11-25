package com.javahawk.controller;

import com.javahawk.entity.Payment;
import com.javahawk.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TransactionController {
    @Autowired
    private TransactionService service;

    @PostMapping("/add")
    public ResponseEntity<Payment> addPayment(@RequestBody Payment payment){
        Payment savedPayment = service.savePayment(payment);
        return new ResponseEntity<>(savedPayment,HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Payment>> getAllTransaction(){
        List<Payment> allTransactions = service.getAllTransactions();
        return new ResponseEntity<>(allTransactions,HttpStatus.OK);
    }

    @GetMapping("/transaction/{transactionId}")
    public ResponseEntity<Payment> getSpecificTransaction(@PathVariable String transactionId){
        Payment specificTransaction = service.getSpecificTransaction(transactionId);
        return new ResponseEntity<>(specificTransaction, HttpStatus.OK);
    }
}
