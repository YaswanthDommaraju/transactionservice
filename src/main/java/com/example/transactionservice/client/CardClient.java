package com.example.transactionservice.client;

import com.example.transactionservice.exception.CardServiceUnavailableException;
import com.example.transactionservice.model.CardResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CardClient {

    private final RestClient restClient;

    public CardClient(RestClient restClient) {
        this.restClient = restClient;
    }

    @Retry(name = "cardService")
    @CircuitBreaker(
            name = "cardService",
            fallbackMethod = "cardServiceFallback"
    )
    public CardResponse getCard(Long cardId) {

        return restClient
                .get()
                .uri("http://localhost:8080/api/cards/{id}", cardId)
                .retrieve()
                .body(CardResponse.class);
    }

    public CardResponse cardServiceFallback(
            Long cardId,
            Throwable throwable) {

        throw new CardServiceUnavailableException(
                "Card service is temporarily unavailable"
        );
    }
}