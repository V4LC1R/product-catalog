package br.com.valcir.product_catalog.product;

import br.com.valcir.product_catalog.IntegrationTest;

import br.com.valcir.product_catalog.factories.BrandFactory;

import br.com.valcir.product_catalog.product.core.domain.models.Brand;
import br.com.valcir.product_catalog.product.core.application.dto.commands.CreateProductCommand;

import br.com.valcir.product_catalog.product.presentation.resources.ProductResource;

import br.com.valcir.product_catalog.product.infra.persistence.entities.ProductEntity;
import br.com.valcir.product_catalog.product.infra.persistence.repositories.SpringDataProductRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.springframework.test.web.servlet.MvcResult;
import tools.jackson.databind.ObjectMapper;

import static org.assertj.core.api.Assertions.assertThat;

@IntegrationTest
public class ProductIntegrationTest  {
    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    BrandFactory brandFactory;

    @Autowired
    SpringDataProductRepository productRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void shouldCreateNewProduct()  throws Exception {
        Brand brand = brandFactory.create();

        CreateProductCommand command = new CreateProductCommand(
                brand.getId(),
                "vasco",
                "da gama"
        );

        MvcResult response = mockMvc.perform(post("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(command))
        ).andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.name").isNotEmpty())
                .andExpect(jsonPath("$.description").isNotEmpty())
                .andExpect(jsonPath("$.brand.id").value(brand.getId().toString()))
                .andExpect(jsonPath("$.brand.name").isNotEmpty())
                .andReturn();

        ProductResource data = objectMapper.readValue(
                response.getResponse().getContentAsString(),
                ProductResource.class
        );

        entityManager.clear();

        ProductEntity found = productRepository.findById(data.id()).orElseThrow();

        assertThat(data.name()).isEqualTo(found.getName());
        assertThat(data.description()).isEqualTo(found.getDescription());
        assertThat(data.brand().id()).isEqualTo(found.getBrand().getId());
    }
}
