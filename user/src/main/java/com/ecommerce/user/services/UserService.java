package com.ecommerce.user.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.user.dto.*;
import com.ecommerce.user.model.*;
import com.ecommerce.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // ----------- Get all Users -----------
    public List<UserResponseDto> getAllUser() {
        return userRepository.findAll().stream()
                .map(user -> mapToDto(user))
                .collect(Collectors.toList());
    }

    // ----------- Create new User -----------
    public UserResponseDto createUser(UserRequestDto userRequestDto) {

        UserEntity user = new UserEntity();
        updateEntity(user, userRequestDto);
        user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        return mapToDto(userRepository.save(user));
    }

    // ----------- Get User By Id -----------
    public UserResponseDto getUserById(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No user found with id: " + id));

        return mapToDto(user);

    }

    // ----------- Update User -----------
    public UserResponseDto updateUser(Long id, UserRequestDto dto) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found!"));
        updateEntity(user, dto);
        return mapToDto(user);
    }

    // ---------- Mapping Methods ------------
    // mapping UserReponse to DTO
    private UserResponseDto mapToDto(UserEntity user) {
        UserResponseDto dto = new UserResponseDto();

        dto.setId(user.getId());
        dto.setFirstname(user.getFirstname());
        dto.setLastname(user.getLastname());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setRole(user.getRole());

        if (user.getAddress() != null) {
            AddressDto addressDto = new AddressDto();
            addressDto.setCity(user.getAddress().getCity());
            addressDto.setCountry(user.getAddress().getCountry());
            addressDto.setState(user.getAddress().getState());
            addressDto.setStreet(user.getAddress().getStreet());
            addressDto.setZipcode(user.getAddress().getZipcode());

            dto.setAddress(addressDto);
        }

        return dto;

    }

    // map the userRequest to userEntity
    private void updateEntity(UserEntity user, UserRequestDto userRequestDto) {

        user.setFirstname(userRequestDto.getFirstname());
        user.setLastname(userRequestDto.getLastname());
        user.setEmail(userRequestDto.getEmail());
        user.setPhone(userRequestDto.getPhone()); 
        if(userRequestDto.getRole() != null)
            user.setRole(userRequestDto.getRole());

        if (userRequestDto.getAddress() != null) {
            Address address = new Address();

            address.setStreet(userRequestDto.getAddress().getStreet());
            address.setState(userRequestDto.getAddress().getState());
            address.setZipcode(userRequestDto.getAddress().getZipcode());
            address.setCity(userRequestDto.getAddress().getCity());
            address.setCountry(userRequestDto.getAddress().getCountry());

            user.setAddress(address);
        }
    }
}
