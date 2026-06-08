package com.ecommerce.product.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ecommerce.product.dto.ProductRequestDto;
import com.ecommerce.product.dto.ProductResponseDto;
import com.ecommerce.product.model.Product;
import com.ecommerce.product.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    // ------------- Get all Active Products -------------
    public List<ProductResponseDto> fetchAllProduct() {
        return productRepository.findByActiveTrue().stream()
                .map(product -> mapToDto(product))
                .collect(Collectors.toList());
    }

    // ------------- Create Product -------------
    public ProductResponseDto createProduct(ProductRequestDto dto) {
        Product product = new Product();
        updateEntity(product, dto);
        return mapToDto(productRepository.save(product));
    }

    // ------------- Update Product -------------
    public ProductResponseDto updateProduct(Long id, ProductRequestDto dto) {
        // find the product by id first
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found!"));
        updateEntity(product, dto);
        return mapToDto(productRepository.save(product));
    }

    // ------------- Delete Product (Soft delete) -------------
    public void deleteProduct(Long id) {
        // mark the product as inactive
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        product.setActive(false);
        productRepository.save(product);

    }

    // ------------- Search Product -------------
    public List<ProductResponseDto> searchProducts(String keyword) {
        return productRepository.searchProducts(keyword).stream()
                .map(product -> mapToDto(product))
                .collect(Collectors.toList());
    }

    // -------------- Mapping Functions ---------------
    private ProductResponseDto mapToDto(Product savedProduct) {
        ProductResponseDto productResponseDto = new ProductResponseDto();

        productResponseDto.setId(savedProduct.getId());
        productResponseDto.setName(savedProduct.getName());
        productResponseDto.setCategory(savedProduct.getCategory());
        productResponseDto.setDescription(savedProduct.getDescription());
        productResponseDto.setPrice(savedProduct.getPrice());
        productResponseDto.setImageUrl(savedProduct.getImageUrl());
        productResponseDto.setStockQuantity(savedProduct.getStockQuantity());
        productResponseDto.setActive(savedProduct.getActive());

        return productResponseDto;
    }

    // map the ProductRequestDto to ProductEntity
    private void updateEntity(Product product, ProductRequestDto productRequestDto) {
        product.setName(productRequestDto.getName());
        product.setDescription(productRequestDto.getDescription());
        product.setPrice(productRequestDto.getPrice());
        product.setStockQuantity(productRequestDto.getStockQuantity());
        product.setImageUrl(productRequestDto.getImageUrl());
        product.setCategory(productRequestDto.getCategory());
    }

    public ProductResponseDto getProduct(Long id) {
        System.out.println("Product id : "+id+ " ---------------------------");
        Product product = productRepository.findById(id)
                        .orElseThrow(()->new RuntimeException("Product not found"));
        return mapToDto(product);
    }

}
