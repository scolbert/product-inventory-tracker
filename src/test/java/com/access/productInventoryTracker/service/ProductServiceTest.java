package com.access.productInventoryTracker.service;

import com.access.productInventoryTracker.dto.ProductDTO;
import com.access.productInventoryTracker.model.Product;
import com.access.productInventoryTracker.repository.ProductRepository;

import static org.mockito.Mockito.when;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class ProductServiceTest {

    @Mock
    ProductRepository productRepository;

    @InjectMocks
    ProductService productService;

    void setupMockProducts() {
        List<Product> mockProducts = Arrays.asList(
                new Product(1L, "Laptop", 1500.0, "Electronics", true),
                new Product(2L, "Smartphone", 800.0, "Electronics", false),
                new Product(3L, "Coffee Maker", 100.0, "Home Appliances", true),
                new Product(4L, "Blender", 150.0, "Home Appliances", true),
                new Product(5L, "T-Shirt", 30.0, "Apparel", true),
                new Product(6L, "Jeans", 45.0, "Apparel", true),
                new Product(7L, "Desk Lamp", 89.99, "Home Appliances", false),
                new Product(8L, "Wall Art", 120.0, "Home Decor", true),
                new Product(9L, "Sneakers", 75.0, "Apparel", true),
                new Product(10L, "Wristwatch", 250.0, "Accessories", false),
                new Product(11L, "Backpack", 60.0, "Accessories", true),
                new Product(12L, "Microwave Oven", 99.0, "Home Appliances", false),
                new Product(13L, "Floor Rug", 150.0, "Home Decor", true),
                new Product(14L, "Speaker", 300.0, "Electronics", true),
                new Product(15L, "E-reader", 200.0, "Electronics", false),
                new Product(16L, "Gaming Console", 499.99, "Electronics", true),
                new Product(17L, "Office Chair", 220.0, "Office Supplies", true),
                new Product(18L, "Pen Set", 29.99, "Office Supplies", true),
                new Product(19L, "Mountain Bike", 489.0, "Outdoor", true),
                new Product(20L, "Camping Tent", 270.0, "Outdoor", false)
        );

        when(productRepository.findAll()).thenReturn(mockProducts);
    }

    void setupAvailableMockProducts() {
        List<Product> mockProducts = Arrays.asList(
                new Product(1L, "Laptop", 1500.0, "Electronics", true),
                new Product(2L, "Smartphone", 800.0, "Electronics", true),
                new Product(3L, "Coffee Maker", 100.0, "Home Appliances", true),
                new Product(4L, "Blender", 150.0, "Home Appliances", true),
                new Product(5L, "T-Shirt", 30.0, "Apparel", true)
        );

        when(productRepository.findAll()).thenReturn(mockProducts);
    }

    void setupUnavailableMockProducts() {
        List<Product> mockProducts = Arrays.asList(
                new Product(1L, "Laptop", 1500.0, "Electronics", false),
                new Product(2L, "Smartphone", 800.0, "Electronics", false),
                new Product(3L, "Coffee Maker", 100.0, "Home Appliances", false),
                new Product(4L, "Blender", 150.0, "Home Appliances", false),
                new Product(5L, "T-Shirt", 30.0, "Apparel", false)
        );

        when(productRepository.findAll()).thenReturn(mockProducts);
    }

    /*
     ************************ Note about methods ending in the word "Fast"  ***********************
     * Because the 'Fast' methods do the filtering in the database, they are tested as integration tests. They can be found
     * in ProductServiceIT.java.
     *
     * Normally I would only use the Fast methods but the assignment instructions and testing framework were geared
     * towards in-memory filtering. Rewriting everything could make it hard for you to compare my answers with other
     * candidates, therefore I decided to implement both approaches.
     */

    /*
     ************************ getAllProducts tests  ***********************
     */
    @Test
    void testGetAllProducts_returnsAllProducts_whenHappyDay() {
        setupMockProducts();

        List<ProductDTO> allProducts = productService.getAllProducts();

        assertEquals(20, allProducts.size());
        assertEquals("Laptop", allProducts.get(0).getName());
        assertEquals("Smartphone", allProducts.get(1).getName());
        assertEquals("Coffee Maker", allProducts.get(2).getName());
        assertEquals("Blender", allProducts.get(3).getName());
        assertEquals("T-Shirt", allProducts.get(4).getName());
        assertEquals("Jeans", allProducts.get(5).getName());
        assertEquals("Desk Lamp", allProducts.get(6).getName());
        assertEquals("Wall Art", allProducts.get(7).getName());
        assertEquals("Sneakers", allProducts.get(8).getName());
        assertEquals("Wristwatch", allProducts.get(9).getName());
        assertEquals("Backpack", allProducts.get(10).getName());
        assertEquals("Microwave Oven", allProducts.get(11).getName());
        assertEquals("Floor Rug", allProducts.get(12).getName());
        assertEquals("Speaker", allProducts.get(13).getName());
        assertEquals("E-reader", allProducts.get(14).getName());
        assertEquals("Gaming Console", allProducts.get(15).getName());
        assertEquals("Office Chair", allProducts.get(16).getName());
        assertEquals("Pen Set", allProducts.get(17).getName());
        assertEquals("Mountain Bike", allProducts.get(18).getName());
        assertEquals("Camping Tent", allProducts.get(19).getName());
    }

    @Test
    void testGetAllProducts_returnsEmptyList_whenNoProductsAvailable() {
        when(productRepository.findAll()).thenReturn(List.of());

        List<ProductDTO> allProducts = productService.getAllProducts();

        assertEquals(0, allProducts.size());
    }




    /*
     ************************ getProductsByCategory tests  ***********************
     */

    @Test
    void testGetProductsByCategory_returnsAllElectronicsProducts_whenHappyDay() {
        setupMockProducts();

        List<ProductDTO> electronicsProducts = productService.getProductsByCategory("Electronics");

        assertEquals(5, electronicsProducts.size());
        assertEquals("Laptop", electronicsProducts.get(0).getName());
        assertEquals("Smartphone", electronicsProducts.get(1).getName());
        assertEquals("Speaker", electronicsProducts.get(2).getName());
        assertEquals("E-reader", electronicsProducts.get(3).getName());
        assertEquals("Gaming Console", electronicsProducts.get(4).getName());
    }

    // I'm using 2 similar happy day scenarios on purpose. There are scenarios where a bug could cause only one category
    // to be returned.
    @Test
    void testGetProductsByCategory_returnsAllHomeApplianceProducts_whenHappyDay() {
        setupMockProducts();

        List<ProductDTO> homeAppliancesProducts = productService.getProductsByCategory("Home Appliances");

        assertEquals(4, homeAppliancesProducts.size());
        assertEquals("Coffee Maker", homeAppliancesProducts.get(0).getName());
        assertEquals("Blender", homeAppliancesProducts.get(1).getName());
        assertEquals("Desk Lamp", homeAppliancesProducts.get(2).getName());
        assertEquals("Microwave Oven", homeAppliancesProducts.get(3).getName());
    }

    @Test
    void testGetProductByCategory_returnsEmptyList_whenCategoryIsNull() {
        setupMockProducts();

        List<ProductDTO> nullCategoryProducts = productService.getProductsByCategory(null);

        assertEquals(0, nullCategoryProducts.size());
    }

    @Test
    void testGetProductByCategory_returnsEmptyList_whenCategoryIsEmpty() {
        setupMockProducts();

        List<ProductDTO> emptyCategoryProducts = productService.getProductsByCategory("");

        assertEquals(0, emptyCategoryProducts.size());
    }

    @Test
    void testGetProductByCategory_returnsEmptyList_whenCategoryDoesNotExist() {
        setupMockProducts();

        List<ProductDTO> nonExistentCategoryProducts = productService.getProductsByCategory("NonExistentCategory");

        assertEquals(0, nonExistentCategoryProducts.size());
    }

    @Test
    void testGetProductByCategory_returnsProductsByCategory_whenCategoryIsMixedCase() {
        setupMockProducts();

        List<ProductDTO> mixedCaseCategoryProducts = productService.getProductsByCategory("hOmE aPpLiAnCeS");

        assertEquals(4, mixedCaseCategoryProducts.size());
        assertEquals("Coffee Maker", mixedCaseCategoryProducts.get(0).getName());
        assertEquals("Blender", mixedCaseCategoryProducts.get(1).getName());
        assertEquals("Desk Lamp", mixedCaseCategoryProducts.get(2).getName());
        assertEquals("Microwave Oven", mixedCaseCategoryProducts.get(3).getName());
    }


    /*
     ************************ getProductsByPriceRange tests  ***********************
     */

    @Test
    void testGetProductsByPriceRange_returnsProductsWithinPriceRange_whenHappyDay() {
        setupMockProducts();

        List<ProductDTO> productsInRange = productService.getProductsByPriceRange(50.0, 200.0);

        assertEquals(9, productsInRange.size());
        assertEquals("Coffee Maker", productsInRange.get(0).getName());
        assertEquals("Blender", productsInRange.get(1).getName());
        assertEquals("Desk Lamp", productsInRange.get(2).getName());
        assertEquals("Wall Art", productsInRange.get(3).getName());
        assertEquals("Sneakers", productsInRange.get(4).getName());
        assertEquals("Backpack", productsInRange.get(5).getName());
        assertEquals("Microwave Oven", productsInRange.get(6).getName());
        assertEquals("Floor Rug", productsInRange.get(7).getName());
        assertEquals("E-reader", productsInRange.get(8).getName());
    }

    @Test
    void testGetProductsByPriceRange_returnsEmptyList_whenNoProductsAreInTheRange() {
        setupMockProducts();

        List<ProductDTO> productsInRange = productService.getProductsByPriceRange(2000.0, 3000.0);

        assertEquals(0, productsInRange.size());
    }

    @Test
    void testGetProductsByPriceRange_returnsProduct_whenPriceRangeMatchesPrice() {
        setupMockProducts();

        List<ProductDTO> productsInRange = productService.getProductsByPriceRange(150.0, 150.0);

        assertEquals(2, productsInRange.size());
        assertEquals("Blender", productsInRange.get(0).getName());
        assertEquals("Floor Rug", productsInRange.get(1).getName());
    }

    @Test
    void testGetProductsByPriceRange_returnsEmptyList_whenMinPriceIsGreaterThanMaxPrice() {
        setupMockProducts();

        List<ProductDTO> productsInRange = productService.getProductsByPriceRange(300.0, 100.0);

        assertEquals(0, productsInRange.size());
    }

    @Test
    void testGetProductsByPriceRange_returnsRangeFromZeroToMax_whenMinPriceIsNegative() {
        setupMockProducts();

        List<ProductDTO> productsInRange = productService.getProductsByPriceRange(-50.0, 100.0);

        assertEquals(8, productsInRange.size());
        assertEquals("Coffee Maker", productsInRange.get(0).getName());
        assertEquals("T-Shirt", productsInRange.get(1).getName());
        assertEquals("Jeans", productsInRange.get(2).getName());
        assertEquals("Desk Lamp", productsInRange.get(3).getName());
        assertEquals("Sneakers", productsInRange.get(4).getName());
        assertEquals("Backpack", productsInRange.get(5).getName());
        assertEquals("Microwave Oven", productsInRange.get(6).getName());
        assertEquals("Pen Set", productsInRange.get(7).getName());
    }

    @Test
    void testGetProductsByPriceRange_returnsEmptyList_whenMaxPriceIsNegative() {
        setupMockProducts();

        List<ProductDTO> productsInRange = productService.getProductsByPriceRange(100.0, -100.0);

        assertEquals(0, productsInRange.size());
    }

    @Test
    void testGetProductsByPriceRange_returnsEmptyList_whenMinPriceAndMaxPriceAreNegative() {
        setupMockProducts();

        List<ProductDTO> productsInRange = productService.getProductsByPriceRange(-100.0, -50.0);

        assertEquals(0, productsInRange.size());
    }

    /*
     ************************ getProductsByAvailability tests  ***********************
     */

    @Test
    void testGetProductsByAvailability_returnsAvailableProducts_whenAvailabilityParameterIsTrue() {
        setupMockProducts();
        List<ProductDTO> availableProducts = productService.getProductsByAvailability(true);
        assertEquals(14, availableProducts.size());
        assertEquals("Laptop", availableProducts.get(0).getName());
        assertEquals("Coffee Maker", availableProducts.get(1).getName());
        assertEquals("Blender", availableProducts.get(2).getName());
        assertEquals("T-Shirt", availableProducts.get(3).getName());
        assertEquals("Jeans", availableProducts.get(4).getName());
        assertEquals("Wall Art", availableProducts.get(5).getName());
        assertEquals("Sneakers", availableProducts.get(6).getName());
        assertEquals("Backpack", availableProducts.get(7).getName());
        assertEquals("Floor Rug", availableProducts.get(8).getName());
        assertEquals("Speaker", availableProducts.get(9).getName());
        assertEquals("Gaming Console", availableProducts.get(10).getName());
        assertEquals("Office Chair", availableProducts.get(11).getName());
        assertEquals("Pen Set", availableProducts.get(12).getName());
        assertEquals("Mountain Bike", availableProducts.get(13).getName());
    }

    @Test
    void testGetProductsByAvailability_returnsUnavailableProducts_whenAvailabilityParameterIsFalse() {
        setupMockProducts();
        List<ProductDTO> unavailableProducts = productService.getProductsByAvailability(false);
        assertEquals(6, unavailableProducts.size());
        assertEquals("Smartphone", unavailableProducts.get(0).getName());
        assertEquals("Desk Lamp", unavailableProducts.get(1).getName());
        assertEquals("Wristwatch", unavailableProducts.get(2).getName());
        assertEquals("Microwave Oven", unavailableProducts.get(3).getName());
        assertEquals("E-reader", unavailableProducts.get(4).getName());
        assertEquals("Camping Tent", unavailableProducts.get(5).getName());
    }

    @Test
    void testGetProductsByAvailability_returnsEmptyList_whenNoProductsAreAvailable() {
        setupUnavailableMockProducts();
        List<ProductDTO> unavailableProducts = productService.getProductsByAvailability(true);
        assertEquals(0, unavailableProducts.size());
    }

    @Test
    void testGetProductsByAvailability_returnsEmptyList_whenNoUnavailableProducts() {
        setupAvailableMockProducts();
        List<ProductDTO> availableProducts = productService.getProductsByAvailability(false);
        assertEquals(0, availableProducts.size());
    }

    @Test
    void testGetProductsByAvailability_returnsEmptyList_whenProductListIsEmpty() {
        when(productRepository.findAll()).thenReturn(List.of()); // this line is not necessary because the default mock would return empty... but it reads better with this here.

        List<ProductDTO> emptyProducts = productService.getProductsByAvailability(true);
        List<ProductDTO> emptyProductsFalse = productService.getProductsByAvailability(false);

        assertEquals(0, emptyProducts.size());
        assertEquals(0, emptyProductsFalse.size());
    }
}