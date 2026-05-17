package com.ecommerce.product.product.service;

import com.ecommerce.product.exception.ProductNotFoundException;
import com.ecommerce.product.repository.ProductRepository;
import com.ecommerce.product.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    @Test
    void shouldFailWhenStockIsNegative() {

        assertThrows(

                IllegalArgumentException.class,

                () -> service.updateStock(1L, -1)
        );
    }

    @Test
    void shouldThrowWhenProductNotFound() {

        given(repository.findById(99L))
                .willReturn(Optional.empty());

        assertThrows(

                ProductNotFoundException.class,

                () -> service.findById(99L)
        );
    }
}