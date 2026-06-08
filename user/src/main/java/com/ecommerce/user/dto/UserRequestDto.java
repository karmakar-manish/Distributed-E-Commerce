package com.ecommerce.user.dto;

import com.ecommerce.user.model.UserRole;

import lombok.Data;

@Data
public class UserRequestDto {
    private String firstname;
    private String lastname;
    private String email;
    private String password;
    private UserRole role;
    private String phone;
    private AddressDto address;
}
