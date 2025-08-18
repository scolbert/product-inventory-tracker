package com.access.productInventoryTracker.service;

import com.access.productInventoryTracker.dto.ProductDTO;
import com.access.productInventoryTracker.model.Product;
import java.util.List;
import java.util.stream.Collectors;

import com.access.productInventoryTracker.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    // The testing framework and instructions seemed to indicate that I should use getAll and then filter. This is not
    // efficient for large datasets. A better approach would be to let the database do the filtering so we aren't processing
    // the entire dataset every time. If the database was doing the filtering then the logic should be tested with an
    // integration test. I wanted to demonstrate both methods. I have implemented the code both ways. If I were doing
    // this in a production environment I would only use the faster approach.
    //
    // Methods that let the database do the filtering are suffixed with "Fast" and are tested in ProductServiceIT.
    // The methods that filter the entire dataset are not suffixed and are tested in ProductServiceTest

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    // Helper method to convert Product to ProductDTO
    private ProductDTO convertToDTO(Product product) {
        return new ProductDTO(
            product.getId(),
            product.getName(),
            product.getPrice(),
            product.getCategory().toLowerCase(),
            product.isAvailable()
        );
    }
    
    // Get all products as DTOs
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }


    public List<ProductDTO> getProductsByCategory(String category) {
        return productRepository.findAll().stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ProductDTO> getProductsByCategoryFast(String category) {
        return productRepository.findByCategoryIgnoreCase(category).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ProductDTO> getProductsByPriceRange(double minPrice, double maxPrice) {
        return productRepository.findAll().stream()
            .filter(product -> product.getPrice() >= minPrice && product.getPrice() <= maxPrice)
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    public List<ProductDTO> getProductsByPriceRangeFast(double minPrice, double maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    public List<ProductDTO> getProductsByAvailability(boolean isAvailable) {
        return productRepository.findAll().stream()
            .filter(product -> product.isAvailable() == isAvailable)
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    public List<ProductDTO> getProductsByAvailabilityFast(boolean isAvailable) {
        return productRepository.findByAvailable(isAvailable).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
}
