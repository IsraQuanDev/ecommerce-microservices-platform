package com.ecommerce.order.client;

import com.ecommerce.order.dto.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "product-service",
        url = "${clients.product-service.url}",
        fallback = ProductClientFallback.class
)
public interface ProductClient {

    @GetMapping("/api/products/{id}")
    ProductResponse getById(
            @PathVariable Long id
    );

    @PutMapping("/api/products/{id}/stock")
    ProductResponse updateStock(
            @PathVariable Long id,
            @RequestParam Integer stock
    );
}