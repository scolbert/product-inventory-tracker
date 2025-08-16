package com.access.productInventoryTracker.repository;

import com.access.productInventoryTracker.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class ProductRepositoryTest {
    @Autowired
    ProductRepository productRepository;

    @BeforeEach
    public void setUp() {
        // Clear the repository before each test
        productRepository.deleteAll();
        createProduct("Laptop", 1200.00, "Electronics", true);
        createProduct("Smartphone", 800.00, "Electronics", true);
        createProduct("Tablet", 600.00, "Electronics", false);
        createProduct("Headphones", 150.00, "Electronics", true);
    }

    // All of these tests are not strictly necessary. They are testing the Spring Repository and not my own code.
    // However, the codebase started with logic that did these tasks. I decided to add them to show that I
    // thought about these edge cases.

    @Test
    public void testFindByCategoryAndAvailableTrueOrderByPriceDesc_returnsOnlyAvailableProducts_whenHappyDay() {
        List<Product> products = productRepository.findByCategoryAndAvailableTrueOrderByPriceDesc("Electronics");
        List<String> expectedProductNames = List.of("Laptop", "Smartphone", "Headphones");
        List<String> UnexpectedProductNames = List.of("Tablet");

        assertFalse(products.isEmpty(), "Expected non-empty list of available products in Electronics category");

        for (Product product : products) {
            assertTrue(expectedProductNames.contains(product.getName()),
                    "Expected product name to be in the list of expected product names");
        }

        for (Product product : products) {
            assertFalse(UnexpectedProductNames.contains(product.getName()),
                    "Unexpected product found in the list of available products");
        }
    }

    @Test
    public void testFindByCategoryAndAvailableTrueOrderByPriceDesc_returnsProperlyOrderedList_whenHappyDay() {
        List<Product> products = productRepository.findByCategoryAndAvailableTrueOrderByPriceDesc("Electronics");

        // Assert that the list is not empty
        assertFalse(products.isEmpty(), "Expected non-empty list of available products in Electronics category");

        // Assert that the products are ordered by price in descending order
        for (int i = 0; i < products.size() - 1; i++) {
            assertTrue(products.get(i).getPrice() >= products.get(i + 1).getPrice(),
                    "Products are not ordered by price in descending order");
        }
    }


     //create a builder method to add products to the database
        private Product createProduct(String name, double price, String category, boolean available) {
            Product product = new Product();
            product.setName(name);
            product.setPrice(price);
            product.setCategory(category);
            product.setAvailable(available);
            return productRepository.save(product);
        }
}
