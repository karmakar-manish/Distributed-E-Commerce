package com.ecommerce.user.controller;

import java.util.Map;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.user.model.UserEntity;
import com.ecommerce.user.repository.UserRepository;
import com.ecommerce.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users/auth")
@RequiredArgsConstructor
public class AuthController {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    /*
     * client sends json like
     * {
     * "username": "user",
     * "password": "password"
     * }
     */
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> req) {
        String email = req.get("email");
        String password = req.get("password");

        // Fetch user from DB
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid Credentials!"));

        // compare the password
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid Credentials!");
        }

        // generate the token
        String token = JwtUtil.generateToken(
            email,
            user.getRole().name()
        );
        return Map.of("token", token);

    }
}
