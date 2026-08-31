package com.example.transactionservice.model;

public class TransactionResponse {

    private Long cardId;
    private double amount;
    private String currency;
    private String status;

    public TransactionResponse(Long cardId, double amount,
                               String currency, String status) {
        this.cardId = cardId;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }

    public Long getCardId() {
        return cardId;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getStatus() {
        return status;
    }
}