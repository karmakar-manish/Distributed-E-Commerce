package com.ecommerce.order.service;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.Map;


@Component
@RequiredArgsConstructor
public class ProductClient {
    private final WebClient webClient;

    public BigDecimal getProductPrice(Long productId)
    {
        @SuppressWarnings("unchecked")
        Map<String, Object>response = webClient.get()       
                .uri("http://localhost:8083/products/"+productId)           
                .retrieve()
                .bodyToMono(Map.class)
                .block();
        System.out.printf("Price : ", response.get("price").toString());
        return new BigDecimal(response.get("price").toString());

    }
}
