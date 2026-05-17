package com.ecommerce.order.service;

import com.ecommerce.order.client.ProductClient;
import com.ecommerce.order.dto.*;
import com.ecommerce.order.entity.Order;
import com.ecommerce.order.exception.InsufficientStockException;
import com.ecommerce.order.repository.OrderRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductClient productClient;

    @InjectMocks
    private OrderService service;

    @Test
    void shouldThrowWhenInsufficientStock() {

        given(productClient.getById(1L))

                .willReturn(

                        new ProductResponse(

                                1L,

                                "Laptop",

                                "Ultrabook",

                                "Computo",

                                BigDecimal.valueOf(3000),

                                1
                        )
                );

        OrderRequest request = new OrderRequest(

                "Ana",

                "ana@test.com",

                List.of(

                        new OrderItemRequest(
                                1L,
                                5
                        )
                )
        );

        assertThrows(

                InsufficientStockException.class,

                () -> service.createOrder(request)
        );
    }

    @Test
    void shouldCreateOrderSuccessfully() {

        given(productClient.getById(1L))

                .willReturn(

                        new ProductResponse(

                                1L,

                                "Laptop",

                                "Ultrabook",

                                "Computo",

                                BigDecimal.valueOf(3000),

                                10
                        )
                );

        given(orderRepository.save(any(Order.class)))

                .willAnswer(invocation -> invocation.getArgument(0));

        OrderRequest request = new OrderRequest(

                "Juan",

                "juan@test.com",

                List.of(

                        new OrderItemRequest(
                                1L,
                                1
                        )
                )
        );

        service.createOrder(request);
    }
}