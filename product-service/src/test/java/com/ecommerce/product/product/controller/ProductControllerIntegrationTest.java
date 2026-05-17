package com.ecommerce.product.product.controller;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCreateProduct() throws Exception {

        mockMvc.perform(

                        post("/api/products")

                                .contentType(MediaType.APPLICATION_JSON)

                                .content("""

                        {

                          "name": "Monitor 4K",

                          "description": "Alta resolución",

                          "category": "Perifericos",

                          "price": 1500,

                          "stock": 10

                        }

                        """)
                )

                .andExpect(status().isCreated())

                .andExpect(jsonPath("$.name")

                        .value("Monitor 4K"));
    }
}