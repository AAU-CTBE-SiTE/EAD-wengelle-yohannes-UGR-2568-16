
package com.site.ai_service.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class AiDataService {

    private final RestClient restClient = RestClient.create();

    public String getAllData() {

        String customers = restClient.get()
                .uri("http://localhost:8080/api/customers")
                .retrieve()
                .body(String.class);

        String orders = restClient.get()
                .uri("http://localhost:8081/api/orders")
                .retrieve()
                .body(String.class);

        String payments = restClient.get()
                .uri("http://localhost:8082/api/payments")
                .retrieve()
                .body(String.class);

        return """
                CUSTOMER DATA:
                %s

                ORDER DATA:
                %s

                PAYMENT DATA:
                %s
                """.formatted(customers, orders, payments);
    }
}
