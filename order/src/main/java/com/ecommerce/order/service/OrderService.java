package com.ecommerce.order.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.order.dto.CartItemDto;
import com.ecommerce.order.model.OrderItem;
import com.ecommerce.order.model.OrderStatus;
import com.ecommerce.order.model.Orders;
import com.ecommerce.order.repository.OrderItemRepository;
import com.ecommerce.order.repository.OrderRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductClient productClient;
    private final CartClient cartClient;

    @Transactional
    public Orders createOrder(Long userId) {

        // Fetch cart of the user
        List<CartItemDto> items = cartClient.getCart(userId);
        System.out.println(items);
        
        if (items == null || items.isEmpty()) {
            throw new RuntimeException("Cart is Empty");
        }

        // Create the Order
        Orders order = new Orders();
        order.setUserId(userId);
        order.setStatus(OrderStatus.CONFIRMED);

        order = orderRepository.save(order);

        BigDecimal total = BigDecimal.ZERO;

        for (CartItemDto dto : items) {
            OrderItem item = new OrderItem();

            item.setOrderId(order.getId());
            item.setProductId(dto.getProductId());
            item.setQuantity(dto.getQuantity());

            // Real price from Product service
            BigDecimal price = productClient.getProductPrice(dto.getProductId());

            item.setPrice(price);

            total = total.add(price.multiply(BigDecimal.valueOf(dto.getQuantity())));

            orderItemRepository.save(item);
        }
        order.setTotalAmount(total);
        orderRepository.save(order);
        
        //clear the cart
        cartClient.clearCart(userId);

        return order;

    }

}
