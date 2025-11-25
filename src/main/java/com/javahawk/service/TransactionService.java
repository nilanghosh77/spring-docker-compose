package com.javahawk.service;

import com.javahawk.entity.Payment;
import com.javahawk.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TransactionService {

    private final PaymentRepository repository;

    public TransactionService(PaymentRepository repository){
        this.repository = repository;
    }

    public Payment savePayment(Payment payment){
        payment.setId(UUID.randomUUID().toString().split("-")[0]);
        Payment savedPayment = repository.save(payment);
        return savedPayment;
    }

    public List<Payment> getAllTransactions(){
        List<Payment> payments = repository.findAll();
        return payments;
    }

    public Payment getSpecificTransaction(String transactionId){
        return repository.findById(transactionId)
                .orElseThrow(() ->new RuntimeException("Transaction not found with id: " + transactionId));
    }
}
