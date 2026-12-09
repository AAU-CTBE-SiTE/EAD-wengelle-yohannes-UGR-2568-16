package com.site.payment_service.client;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Component
public class OrderClient {

    private final RestClient restClient = RestClient.create();

    public void checkOrderExists(Long orderId) {

        try {
            restClient.get()
                    .uri("http://localhost:8081/api/orders/{orderId}/details",
                            orderId)
                    .retrieve()
                    .body(String.class);

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Order not found"
            );
        }
    }
}
