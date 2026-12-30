package org.yearup.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)

public class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;
    private ProductService productService;


    @BeforeEach
    void setUp() {
        //Mock repo used as the dependency for the service.
        productService = new ProductService(productRepository);
    }

    @Test
    void search_withoutFilters_returnsAllProducts() {

        //Arrange
        Product product1 = new Product();
        product1.setPrice(new BigDecimal("49.99"));
        product1.setFeatured(true);

        Product product2 = new Product();
        product2.setPrice(new BigDecimal("79.99"));
        product2.setFeatured(false);
        //One product is set to false in order to test whether the class is excluding non-featured items when no filters are set.
        //Test fails if product2 is not returned
        when(productRepository.findAll()).thenReturn(List.of(product1, product2));


        //Act

        List<Product> actual = productService.search(null, null, null, null);
        //Null in place of filters.

        //Assert
        assertEquals(2, actual.size());

    }
}