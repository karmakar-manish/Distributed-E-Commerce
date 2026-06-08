package com.ecommerce.order.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.ecommerce.order.dto.CartItemDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartClient {
    private final WebClient webClient;

    public List<CartItemDto> getCart(Long userId) {
        return webClient.get()
                .uri("http://localhost:8085/cart?userId=" + userId)
                .retrieve()
                .bodyToFlux(CartItemDto.class)
                .collectList()
                .block();
    }

    public void clearCart(Long userId) {
        webClient.delete()
                .uri("http://localhost:8085/cart/clear?userId=" + userId)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
