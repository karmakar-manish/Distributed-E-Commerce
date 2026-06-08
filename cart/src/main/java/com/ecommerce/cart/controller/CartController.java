package com.ecommerce.cart.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.cart.dto.CartItemRequestDto;
import com.ecommerce.cart.model.CartItem;
import com.ecommerce.cart.service.CartService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;
   

    // Add an item to the cart 
    @PostMapping
    public ResponseEntity<Void> addToCart(@RequestParam Long userId, @RequestBody CartItemRequestDto dto) {
        
        cartService.addToCart(userId, dto);
        return ResponseEntity.ok().build();
    }

    // Delete an item from the cart 
    @DeleteMapping
    public ResponseEntity<Void>removeFromCart(@RequestParam Long userId, @RequestParam Long productId)
    {
        cartService.removeFromCart(userId, productId);
        return ResponseEntity.noContent().build();
    }

    // Get the cart of an User
    @GetMapping
    public ResponseEntity<List<CartItem>>getCart(@RequestParam Long userId)
    {
        return ResponseEntity.ok(cartService.getCart(userId));
    }

    @DeleteMapping("/clear")
    public ResponseEntity<Void>clearCart(@RequestParam Long userId)
    {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}
