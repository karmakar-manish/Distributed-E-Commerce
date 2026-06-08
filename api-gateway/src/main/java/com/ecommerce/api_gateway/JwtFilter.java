package com.ecommerce.api_gateway;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.ecommerce.api_gateway.util.JwtUtil;

import io.jsonwebtoken.Claims;
import reactor.core.publisher.Mono;


@Component
public class JwtFilter implements GlobalFilter {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest()
                .getURI()
                .getPath();

        // ---Allow Login API without token
        if (path.contains("/users/auth/login")) {
            return chain.filter(exchange);
        }
        // 🔹 Extract Authorization header
        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst("Authorization");

        // 🔹 Check token presence
        if (authHeader == null ||
                !authHeader.startsWith("Bearer ")) {

            throw new RuntimeException("Missing token");
        }

        // 🔹 Remove "Bearer "
        String token = authHeader.substring(7);

        // 🔹 Validate token
        Claims claims = JwtUtil.validateToken(token);

        // 🔹 Extract details
        String email = claims.getSubject();

        String role = claims.get("role", String.class);

        // 🔹 Get request info
        String method = exchange.getRequest()
                .getMethod()
                .name();

        // 🔥 ADMIN-only rule
        if (path.contains("/products")
                && method.equals("POST")) {

            if (!role.equals("ADMIN")) {
                throw new RuntimeException(
                        "Access denied! ADMIN only");
            }
        }

        return chain.filter(exchange);
    }
}
