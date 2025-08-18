package com.access.productInventoryTracker.service;

import com.access.productInventoryTracker.dto.ProductDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Sql(scripts = "/test-data.sql")
public class ProductServiceIT {

    @Autowired
    private ProductService productService;


    @Test
    public void testGetProductsByCategoryFast_returnsProductsByCategoryUsingElectronics_whenHappyDayIT() {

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
    public void testGetProductsByCategoryFast_returnsProductsByCategoryUsingHomeAppliances_whenHappyDay() {

        List<ProductDTO> homeAppliancesProducts = productService.getProductsByCategoryFast("Home Appliances");

        assertEquals(4, homeAppliancesProducts.size());
        assertEquals("Coffee Maker", homeAppliancesProducts.get(0).getName());
        assertEquals("Blender", homeAppliancesProducts.get(1).getName());
        assertEquals("Desk Lamp", homeAppliancesProducts.get(2).getName());
        assertEquals("Microwave Oven", homeAppliancesProducts.get(3).getName());
    }

    @Test
    public void testGetProductByCategoryFast_returnsEmptyList_whenCategoryIsNull() {

        List<ProductDTO> nullCategoryProducts = productService.getProductsByCategoryFast(null);

        assertEquals(0, nullCategoryProducts.size());
    }
    @Test
    public void testGetProductByCategoryFast_returnsEmptyList_whenCategoryIsEmpty() {

        List<ProductDTO> emptyCategoryProducts = productService.getProductsByCategoryFast("");

        assertEquals(0, emptyCategoryProducts.size());
    }

    @Test
    public void testGetProductByCategoryFast_returnsEmptyList_whenCategoryDoesNotExist() {

        List<ProductDTO> nonExistentCategoryProducts = productService.getProductsByCategoryFast("NonExistentCategory");

        assertEquals(0, nonExistentCategoryProducts.size());
    }

    @Test
    public void testGetProductByCategoryFast_returnsProductsByCategory_whenCategoryIsMixedCase() {

        List<ProductDTO> mixedCaseCategoryProducts = productService.getProductsByCategoryFast("hOmE aPpLiAnCeS");

        assertEquals(4, mixedCaseCategoryProducts.size());
        assertEquals("Coffee Maker", mixedCaseCategoryProducts.get(0).getName());
        assertEquals("Blender", mixedCaseCategoryProducts.get(1).getName());
        assertEquals("Desk Lamp", mixedCaseCategoryProducts.get(2).getName());
        assertEquals("Microwave Oven", mixedCaseCategoryProducts.get(3).getName());
    }
}
