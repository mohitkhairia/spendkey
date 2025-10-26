package com.shopapp.service;

import com.shopapp.dto.ProductDto;
import com.shopapp.entity.Category;
import com.shopapp.entity.Product;
import com.shopapp.repository.CategoryRepository;
import com.shopapp.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository,
                          CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }
    public List<ProductDto> findProductsByCategory(Long categoryId) {
        Optional<Category> rootOpt = categoryRepository.findById(categoryId);
        if (rootOpt.isEmpty()) {
            return Collections.emptyList();
        }

        List<Long> catIds = new ArrayList<>();
        collectCategoryIds(rootOpt.get(), catIds);

        List<Product> products = productRepository.findByCategoryIdInAndAvailabilityQtyGreaterThan(catIds, 0);
        return products.stream().map(this::toDto).collect(Collectors.toList());
    }

    private void collectCategoryIds(Category cat, List<Long> out) {
        out.add(cat.getId());
        if (cat.getChildren() != null) {
            for (Category c : cat.getChildren()) {
                collectCategoryIds(c, out);
            }
        }
    }

    private ProductDto toDto(Product p) {
        ProductDto dto = new ProductDto();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setPrice(p.getPrice());
        dto.setAvailabilityQty(p.getAvailabilityQty());
        dto.setCategoryId(p.getCategory() != null ? p.getCategory().getId() : null);
        return dto;
    }
}
