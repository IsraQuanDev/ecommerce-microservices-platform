package com.ecommerce.order.service;

import com.ecommerce.order.client.ProductClient;
import com.ecommerce.order.dto.*;
import com.ecommerce.order.entity.Order;
import com.ecommerce.order.entity.OrderItem;
import com.ecommerce.order.enums.OrderStatus;
import com.ecommerce.order.exception.InsufficientStockException;
import com.ecommerce.order.exception.OrderNotFoundException;
import com.ecommerce.order.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    @Transactional
    public OrderResponse createOrder(OrderRequest request) {

        Order order = new Order();

        order.setCustomerName(request.customerName());
        order.setCustomerEmail(request.customerEmail());
        order.setStatus(OrderStatus.CONFIRMED);
        order.setCreatedAt(LocalDateTime.now());

        BigDecimal total = BigDecimal.ZERO;

        List<OrderItem> items = new ArrayList<>();

        for (OrderItemRequest itemRequest : request.items()) {

            ProductResponse product =
                    productClient.getById(
                            itemRequest.productId()
                    );

            if (product.stock() < itemRequest.quantity()) {

                throw new InsufficientStockException(
                        product.id()
                );
            }

            OrderItem item = new OrderItem();

            item.setOrder(order);
            item.setProductId(product.id());
            item.setProductName(product.name());
            item.setQuantity(itemRequest.quantity());
            item.setPrice(product.price());

            items.add(item);

            total = total.add(
                    product.price().multiply(
                            BigDecimal.valueOf(
                                    itemRequest.quantity()
                            )
                    )
            );

            productClient.updateStock(
                    product.id(),
                    product.stock() - itemRequest.quantity()
            );
        }

        order.setItems(items);
        order.setTotalAmount(total);

        return mapToResponse(
                orderRepository.save(order)
        );
    }

    public OrderResponse findById(Long id) {

        return orderRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() ->
                        new OrderNotFoundException(id)
                );
    }

    public List<OrderResponse> findByCustomer(String email) {

        return orderRepository.findByCustomerEmail(email)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private OrderResponse mapToResponse(Order order) {

        List<OrderItemResponse> itemResponses =
                order.getItems()
                        .stream()
                        .map(i -> new OrderItemResponse(
                                i.getProductId(),
                                i.getProductName(),
                                i.getQuantity(),
                                i.getPrice()
                        ))
                        .toList();

        return new OrderResponse(
                order.getId(),
                order.getCustomerName(),
                order.getCustomerEmail(),
                order.getTotalAmount(),
                order.getStatus().name(),
                order.getCreatedAt(),
                itemResponses
        );
    }
}