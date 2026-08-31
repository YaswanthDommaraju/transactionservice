package com.example.transactionservice.service;

import com.example.transactionservice.client.CardClient;
import com.example.transactionservice.model.CardResponse;
import com.example.transactionservice.model.TransactionRequest;
import com.example.transactionservice.model.TransactionResponse;
import com.example.transactionservice.repository.TransactionRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class TransactionServiceTest {

    @Test
    void activeCardShouldApproveTransaction() {

        CardClient cardClient = mock(CardClient.class);
        TransactionRepository transactionRepository =
                mock(TransactionRepository.class);

        TransactionService transactionService =
                new TransactionService(
                        cardClient,
                        transactionRepository
                );

        CardResponse card = new CardResponse();
        card.setId(2L);
        card.setCardHolderName("John Smith");
        card.setCardType("MASTERCARD");
        card.setStatus("ACTIVE");

        when(cardClient.getCard(2L))
                .thenReturn(card);

        TransactionRequest request = new TransactionRequest();
        request.setCardId(2L);
        request.setAmount(150.00);
        request.setCurrency("GBP");

        TransactionResponse response =
                transactionService.processTransaction(request);

        assertEquals("APPROVED", response.getStatus());
        assertEquals(2L, response.getCardId());
        assertEquals(150.00, response.getAmount());
        assertEquals("GBP", response.getCurrency());

        verify(cardClient, times(1))
                .getCard(2L);

        verify(transactionRepository, times(1))
                .save(any());
    }

    @Test
    void blockedCardShouldDeclineTransaction() {

        CardClient cardClient = mock(CardClient.class);
        TransactionRepository transactionRepository =
                mock(TransactionRepository.class);

        TransactionService transactionService =
                new TransactionService(
                        cardClient,
                        transactionRepository
                );

        CardResponse card = new CardResponse();
        card.setId(2L);
        card.setCardHolderName("John Smith");
        card.setCardType("MASTERCARD");
        card.setStatus("BLOCKED");

        when(cardClient.getCard(2L))
                .thenReturn(card);

        TransactionRequest request = new TransactionRequest();
        request.setCardId(2L);
        request.setAmount(150.00);
        request.setCurrency("GBP");

        TransactionResponse response =
                transactionService.processTransaction(request);

        assertEquals("DECLINED", response.getStatus());
        assertEquals(2L, response.getCardId());
        assertEquals(150.00, response.getAmount());
        assertEquals("GBP", response.getCurrency());

        verify(cardClient, times(1))
                .getCard(2L);

        verify(transactionRepository, times(1))
                .save(any());
    }
}
