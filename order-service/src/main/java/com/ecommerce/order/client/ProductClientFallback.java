package com.ecommerce.order.client;

import com.ecommerce.order.dto.ProductResponse;
import com.ecommerce.order.exception.ServiceUnavailableException;
import org.springframework.stereotype.Component;

@Component
public class ProductClientFallback implements ProductClient {

    @Override
    public ProductResponse getById(Long id) {

        throw new ServiceUnavailableException(
                "Product Service no disponible"
        );
    }

    @Override
    public ProductResponse updateStock(Long id, Integer stock) {

        throw new ServiceUnavailableException(
                "Product Service no disponible"
        );
    }
}