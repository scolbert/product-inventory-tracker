package com.access.productInventoryTracker.repository;

import com.access.productInventoryTracker.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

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

    }


    // This test is not strictly necessary. It tests behavior provided by the Spring Repository and not my own code.
    // I decided to include this one to show how I would have written it if I had to. Other tests that would belong in
    // this class if I implemented the repository myself would include testing if category were empty, if category were
    // null, if I used a non-existent category, case insensitivity, no products available, etc.

    @Test
    public void testFindByCategoryAndAvailableTrueOrderByPriceDesc_returnsOnlyAvailableProducts_whenHappyDay() {
        createProduct("Laptop", 1200.00, "Electronics", true);
        createProduct("Smartphone", 800.00, "Electronics", true);
        createProduct("Tablet", 600.00, "Electronics", false);
        createProduct("Headphones", 150.00, "Electronics", true);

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


    //create a builder method to add products to the database
    private void createProduct (String name,double price, String category,boolean available){
        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        product.setCategory(category);
        product.setAvailable(available);
        productRepository.save(product);
    }
}
