package com.access.productInventoryTracker.service;

import com.access.productInventoryTracker.dto.ProductDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest
@Sql(scripts = "/test-data.sql")
public class ProductServiceIT {

    @Autowired
    ProductService productService;

    /*
     ************************ getProductsByCategory tests  ***********************
     */

    @Test
    void testGetProductsByCategoryFast_returnsProductsByCategoryUsingElectronics_whenHappyDayIT() {

        List<ProductDTO> electronicsProducts = productService.getProductsByCategoryFast("Electronics");

        assertEquals(5, electronicsProducts.size());
        assertEquals("Laptop", electronicsProducts.get(0).getName());
        assertEquals("Smartphone", electronicsProducts.get(1).getName());
        assertEquals("Speaker", electronicsProducts.get(2).getName());
        assertEquals("E-reader", electronicsProducts.get(3).getName());
        assertEquals("Gaming Console", electronicsProducts.get(4).getName());
    }

    // I'm using 2 similar happy day scenarios on purpose. There are scenarios where a bug could cause the method to
    // always assign the electronics category to products.
    @Test
    void testGetProductsByCategoryFast_returnsProductsByCategoryUsingHomeAppliances_whenHappyDay() {

        List<ProductDTO> homeAppliancesProducts = productService.getProductsByCategoryFast("Home Appliances");

        assertEquals(4, homeAppliancesProducts.size());
        assertEquals("Coffee Maker", homeAppliancesProducts.get(0).getName());
        assertEquals("Blender", homeAppliancesProducts.get(1).getName());
        assertEquals("Desk Lamp", homeAppliancesProducts.get(2).getName());
        assertEquals("Microwave Oven", homeAppliancesProducts.get(3).getName());
    }

    @Test
    void testGetProductByCategoryFast_returnsEmptyList_whenCategoryIsNull() {

        List<ProductDTO> nullCategoryProducts = productService.getProductsByCategoryFast(null);

        assertEquals(0, nullCategoryProducts.size());
    }

    @Test
    void testGetProductByCategoryFast_returnsEmptyList_whenCategoryIsEmpty() {

        List<ProductDTO> emptyCategoryProducts = productService.getProductsByCategoryFast("");

        assertEquals(0, emptyCategoryProducts.size());
    }

    @Test
    void testGetProductByCategoryFast_returnsEmptyList_whenCategoryDoesNotExist() {

        List<ProductDTO> nonExistentCategoryProducts = productService.getProductsByCategoryFast("NonExistentCategory");

        assertEquals(0, nonExistentCategoryProducts.size());
    }

    @Test
    void testGetProductByCategoryFast_returnsProductsByCategory_whenCategoryIsMixedCase() {

        List<ProductDTO> mixedCaseCategoryProducts = productService.getProductsByCategoryFast("hOmE aPpLiAnCeS");

        assertEquals(4, mixedCaseCategoryProducts.size());
        assertEquals("Coffee Maker", mixedCaseCategoryProducts.get(0).getName());
        assertEquals("Blender", mixedCaseCategoryProducts.get(1).getName());
        assertEquals("Desk Lamp", mixedCaseCategoryProducts.get(2).getName());
        assertEquals("Microwave Oven", mixedCaseCategoryProducts.get(3).getName());
    }

    /*
     ************************ getProductsByPriceRangeFast tests  ***********************
     */

    @Test
    void testGetProductsByPriceRangeFast_returnsProductsWithinPriceRange_whenHappyDay() {

        List<ProductDTO> productsInRange = productService.getProductsByPriceRangeFast(50.0, 200.0);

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
    void testGetProductsByPriceRangeFast_returnsEmptyList_whenNoProductsAreInTheRange() {

        List<ProductDTO> productsInRange = productService.getProductsByPriceRangeFast(2000.0, 3000.0);

        assertEquals(0, productsInRange.size());
    }

    @Test
    void testGetProductsByPriceRangeFast_returnsProduct_whenPriceRangeMatchesPrice() {

        List<ProductDTO> productsInRange = productService.getProductsByPriceRangeFast(150.0, 150.0);

        assertEquals(2, productsInRange.size());
        assertEquals("Blender", productsInRange.get(0).getName());
        assertEquals("Floor Rug", productsInRange.get(1).getName());
    }

    @Test
    void testGetProductsByPriceRangeFast_returnsEmptyList_whenMinPriceIsGreaterThanMaxPrice() {

        List<ProductDTO> productsInRange = productService.getProductsByPriceRangeFast(300.0, 100.0);

        assertEquals(0, productsInRange.size());
    }

    @Test
    void testGetProductsByPriceRangeFast_returnsRangeFromZeroToMax_whenMinPriceIsNegative() {

        List<ProductDTO> productsInRange = productService.getProductsByPriceRangeFast(-50.0, 100.0);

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
    void testGetProductsByPriceRangeFast_returnsEmptyList_whenMaxPriceIsNegative() {

        List<ProductDTO> productsInRange = productService.getProductsByPriceRangeFast(100.0, -100.0);

        assertEquals(0, productsInRange.size());
    }

    @Test
    void testGetProductsByPriceRangeFast_returnsEmptyList_whenMinPriceAndMaxPriceAreNegative() {

        List<ProductDTO> productsInRange = productService.getProductsByPriceRangeFast(-100.0, -50.0);

        assertEquals(0, productsInRange.size());
    }

    /*
     ************************ getProductsByAvailabilityFast tests  ***********************
     */

    @Test
    void testGetProductsByAvailabilityFast_returnsAvailableProducts_whenAvailabilityParameterIsTrue() {

        List<ProductDTO> availableProducts = productService.getProductsByAvailabilityFast(true);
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
    void testGetProductsByAvailabilityFast_returnsUnavailableProducts_whenAvailabilityParameterIsFalse() {

        List<ProductDTO> unavailableProducts = productService.getProductsByAvailabilityFast(false);
        assertEquals(6, unavailableProducts.size());
        assertEquals("Smartphone", unavailableProducts.get(0).getName());
        assertEquals("Desk Lamp", unavailableProducts.get(1).getName());
        assertEquals("Wristwatch", unavailableProducts.get(2).getName());
        assertEquals("Microwave Oven", unavailableProducts.get(3).getName());
        assertEquals("E-reader", unavailableProducts.get(4).getName());
        assertEquals("Camping Tent", unavailableProducts.get(5).getName());
    }
}

//TODO convert all filtering to be done in the database
//TODO remove comments and extra filtering logic. Remove 'fast' keyword.
//TODO make sure that tests still make sense after removing the 'fast' keyword and extra filtering logic.
//
//TODO check for miss test cases
//TODO check for sloppy or unclean code
//TODO check for code smells
//TODO check for performance issues
//TODO check for bugs
//TODO check for best practices
//TODO check for suboptimal code
//TODO Check for better error handling
//TODO check for formatting or code style issues
//TODO check for more robust validation
//TODO check for improved naming conventions
//TODO check for enhanced code organization
//TODO check for better test coverage
//TODO check for security issues
//TODO check for other issues
//TODO consider if I should change code to use a database for filtering
//TODO consider if I should change tests to use a database for filter testing
//TODO use AI to make comments more clear

//TODO test getAllProducts
