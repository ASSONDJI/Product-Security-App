package com.example.INAF.Security.Product;

import com.example.INAF.Security.Product.Api.Dto.ProductRequestDto;
import com.example.INAF.Security.Product.Api.Dto.ProductResponseDto;
import com.example.INAF.Security.Product.Application.Exception.ProductNotFoundException;
import com.example.INAF.Security.Product.Application.ServiceImpl.ProductServiceImpl;
import com.example.INAF.Security.Product.Domain.ProductModel;
import com.example.INAF.Security.Product.Infrastructure.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createProduct_shouldReturnProductResponseDto() {
        ProductRequestDto request = new ProductRequestDto("Laptop", 1200.0, 5);
        ProductModel saved = new ProductModel(1, "Laptop", 1200.0, 5);

        when(productRepository.save(any(ProductModel.class))).thenReturn(saved);

        ProductResponseDto response = productService.createProduct(request);

        assertNotNull(response);
        assertEquals("Laptop", response.name());
        assertEquals(1200.0, response.price());
        verify(productRepository, times(1)).save(any(ProductModel.class));
    }

    @Test
    void getProduct_shouldReturnPageOfProducts() {
        ProductModel product = new ProductModel(1, "Phone", 800.0, 10);
        Page<ProductModel> page = new PageImpl<>(List.of(product));

        when(productRepository.findAll(any(PageRequest.class))).thenReturn(page);

        Page<ProductResponseDto> result = productService.getProduct(0, 10);

        assertEquals(1, result.getTotalElements());
        assertEquals("Phone", result.getContent().get(0).name());
    }

    @Test
    void updateProduct_whenProductExists_shouldUpdateAndReturnDto() {
        ProductRequestDto request = new ProductRequestDto("Tablet", 500.0, 20);
        ProductModel existing = new ProductModel(1, "Phone", 800.0, 10);

        when(productRepository.findById(1)).thenReturn(Optional.of(existing));
        when(productRepository.save(any(ProductModel.class))).thenReturn(existing);

        ProductResponseDto response = productService.updateProduct(1, request);

        assertEquals("Tablet", response.name());
        assertEquals(500.0, response.price());
        assertEquals(20, response.quantity());
    }

    @Test
    void updateProduct_whenProductNotFound_shouldThrowException() {
        ProductRequestDto request = new ProductRequestDto("Tablet", 500.0, 20);

        when(productRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> productService.updateProduct(1, request));
    }

    @Test
    void deleteProduct_whenProductExists_shouldDelete() {
        ProductModel existing = new ProductModel(1, "Phone", 800.0, 10);

        when(productRepository.findById(1)).thenReturn(Optional.of(existing));
        doNothing().when(productRepository).delete(existing);

        boolean result = productService.deleteProduct(1);

        assertTrue(result);
        verify(productRepository, times(1)).delete(existing);
    }

    @Test
    void deleteProduct_whenProductNotFound_shouldThrowException() {
        when(productRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> productService.deleteProduct(1));
    }
}
