package com.ecommerce.order.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;

public record OrderRequest(

        @NotBlank
        String customerName,

        @Email
        String customerEmail,

        @NotEmpty
        List<@Valid OrderItemRequest> items
) {
}