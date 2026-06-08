package com.ecommerce.user.dto;


import com.ecommerce.user.model.UserRole;

import lombok.Data;

@Data   //getter, setter, requiredArgs constructor
public class UserResponseDto {
    private Long id;
    private String firstname;
    private String lastname;
    private String email;
    private String phone;
    private UserRole role;

    private AddressDto address;
}
