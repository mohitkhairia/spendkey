package com.shopapp.controller;

import com.shopapp.dto.CartItemDto;
import com.shopapp.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cart")
@CrossOrigin(origins = "*")
public class CartController {

    private final CartService cartService;
    private static final Long DEMO_USER_ID = 1L;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public List<CartItemDto> getCart() {
        return cartService.getCartForUser(DEMO_USER_ID);
    }


    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestBody Map<String, Object> body) {
        try {
            Long productId = Long.valueOf(String.valueOf(body.get("productId")));
            Integer quantity = Integer.valueOf(String.valueOf(body.get("quantity")));
            CartItemDto added = cartService.addToCart(DEMO_USER_ID, productId, quantity);
            return ResponseEntity.ok(added);
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }
}
