package com.example.INAF.Security.Product;

import com.example.INAF.Security.Product.Domain.ProductModel;
import com.example.INAF.Security.Product.Infrastructure.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductRepository productRepository;

    @BeforeEach
    void setup() {
        productRepository.deleteAll();
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void createProduct_shouldReturnCreatedProduct() throws Exception {
        String json = """
                {
                  "name": "Keyboard",
                  "price": 45.0,
                  "quantity": 15
                }
                """;

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("Keyboard")))
                .andExpect(jsonPath("$.price", is(45.0)))
                .andExpect(jsonPath("$.quantity", is(15)));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void getAllProducts_shouldReturnList() throws Exception {
        ProductModel product = new ProductModel(null, "Mouse", 25.0, 30);
        productRepository.save(product);

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].name", is("Mouse")))
                .andExpect(jsonPath("$.content[0].price", is(25.0)))
                .andExpect(jsonPath("$.content[0].quantity", is(30)));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void updateProduct_shouldReturnUpdatedProduct() throws Exception {
        ProductModel product = new ProductModel(null, "Monitor", 200.0, 5);
        ProductModel saved = productRepository.save(product);

        String json = """
                {
                  "name": "Monitor HD",
                  "price": 220.0,
                  "quantity": 7
                }
                """;

        mockMvc.perform(put("/api/products/" + saved.getIdProduct())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("Monitor HD")))
                .andExpect(jsonPath("$.price", is(220.0)))
                .andExpect(jsonPath("$.quantity", is(7)));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void deleteProduct_shouldRemoveProduct() throws Exception {
        ProductModel product = new ProductModel(null, "Camera", 500.0, 3);
        ProductModel saved = productRepository.save(product);

        mockMvc.perform(delete("/api/products/" + saved.getIdProduct()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Produit supprimé avec succès")));
    }
}
