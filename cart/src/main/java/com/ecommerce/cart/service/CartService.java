package com.ecommerce.cart.service;

// import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.cart.dto.CartItemRequestDto;
import com.ecommerce.cart.model.CartItem;
import com.ecommerce.cart.repository.CartItemRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartItemRepository cartItemRepository;

    public void addToCart(Long userId, CartItemRequestDto dto) {
        CartItem item = new CartItem();
        item.setUserId(userId);
        item.setProductId(dto.getProductId());
        item.setQuantity(dto.getQuantity());

        //Temp price (later for product-service)
        // item.setPrice(new BigDecimal(100));

        cartItemRepository.save(item);
    }

    public void removeFromCart(Long userId, Long productId) {
        cartItemRepository.deleteByUserIdAndProductId(userId, productId);
    }

   
    public List<CartItem> getCart(Long userId) {
        return cartItemRepository.findByUserId(userId);
    }

    //clear all the products in the cart for the user
    @Transactional
    public void clearCart(Long userId) {
        
        cartItemRepository.deleteByUserId(userId);

    }

}
