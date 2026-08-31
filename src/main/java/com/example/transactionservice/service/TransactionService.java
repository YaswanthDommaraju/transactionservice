package com.example.transactionservice.service;

import com.example.transactionservice.client.CardClient;
import com.example.transactionservice.model.CardResponse;
import com.example.transactionservice.model.Transaction;
import com.example.transactionservice.model.TransactionRequest;
import com.example.transactionservice.model.TransactionResponse;
import com.example.transactionservice.repository.TransactionRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TransactionService {

    private static final Logger log =
            LoggerFactory.getLogger(TransactionService.class);

    private final CardClient cardClient;
    private final TransactionRepository transactionRepository;

    public TransactionService(
            CardClient cardClient,
            TransactionRepository transactionRepository) {

        this.cardClient = cardClient;
        this.transactionRepository = transactionRepository;
    }

    public TransactionResponse processTransaction(TransactionRequest request) {

        log.info(
                "Processing transaction: cardId={}, amount={}, currency={}",
                request.getCardId(),
                request.getAmount(),
                request.getCurrency()
        );

        CardResponse card =
                cardClient.getCard(request.getCardId());

        String transactionStatus;

        if ("ACTIVE".equalsIgnoreCase(card.getStatus())) {
            transactionStatus = "APPROVED";
        } else {
            transactionStatus = "DECLINED";
        }

        log.info(
                "Transaction result: cardId={}, status={}",
                request.getCardId(),
                transactionStatus
        );

        Transaction transaction = new Transaction(
                request.getCardId(),
                request.getAmount(),
                request.getCurrency(),
                transactionStatus,
                LocalDateTime.now()
        );

        transactionRepository.save(transaction);

        return new TransactionResponse(
                request.getCardId(),
                request.getAmount(),
                request.getCurrency(),
                transactionStatus
        );
    }
}
