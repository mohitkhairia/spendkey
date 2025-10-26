package com.shopapp.controller;

import com.shopapp.dto.ProductDto;
import com.shopapp.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductDto> getProductsByCategory(@RequestParam Long categoryId) {
        return productService.findProductsByCategory(categoryId);
    }
}
