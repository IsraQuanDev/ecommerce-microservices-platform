package com.ecommerce.order.controller;

import com.ecommerce.order.dto.OrderRequest;
import com.ecommerce.order.dto.OrderResponse;
import com.ecommerce.order.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @Operation(
            summary = "Crear pedido",
            description = "Registrar un pedido y descontar stock"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Pedido creado"
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Stock insuficiente"
            ),
            @ApiResponse(
                    responseCode = "503",
                    description = "Product Service no disponible"
            )
    })
    @PostMapping
    public ResponseEntity<OrderResponse> create(
            @Valid @RequestBody OrderRequest request
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.createOrder(request));
    }

    @Operation(
            summary = "Buscar pedido por ID",
            description = "Consultar detalle de un pedido"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Pedido encontrado"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Pedido no encontrado"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> findById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                service.findById(id)
        );
    }

    @Operation(
            summary = "Buscar pedidos por cliente",
            description = "Listar pedidos por correo electrónico"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Listado de pedidos"
    )
    @GetMapping
    public ResponseEntity<List<OrderResponse>> findByCustomer(
            @RequestParam String customerEmail
    ) {

        return ResponseEntity.ok(
                service.findByCustomer(customerEmail)
        );
    }
}