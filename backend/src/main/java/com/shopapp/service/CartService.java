package com.shopapp.service;

import com.shopapp.dto.CartItemDto;
import com.shopapp.entity.Cart;
import com.shopapp.entity.Product;
import com.shopapp.repository.CartRepository;
import com.shopapp.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    public List<CartItemDto> getCartForUser(Long userId) {
        List<Cart> items = cartRepository.findByUserId(userId);
        return items.stream().map(this::toDto).collect(Collectors.toList());
    }

    @Transactional
    public CartItemDto addToCart(Long userId, Long productId, Integer quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        if (product.getAvailabilityQty() == null || product.getAvailabilityQty() < quantity) {
            throw new IllegalArgumentException("Insufficient stock");
        }

        Cart existing = cartRepository.findByUserIdAndProductId(userId, productId);
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + quantity);
            Cart saved = cartRepository.save(existing);
            return toDto(saved);
        }

        Cart cart = new Cart();
        cart.setUserId(userId);
        cart.setProduct(product);
        cart.setQuantity(quantity);
        Cart saved = cartRepository.save(cart);
        return toDto(saved);
    }

    private CartItemDto toDto(Cart item) {
        BigDecimal unit = item.getProduct().getPrice();
        BigDecimal total = unit.multiply(BigDecimal.valueOf(item.getQuantity()));
        return new CartItemDto(
                item.getId(),
                item.getProduct().getId(),
                item.getProduct().getName(),
                item.getQuantity(),
                unit,
                total
        );
    }
}
