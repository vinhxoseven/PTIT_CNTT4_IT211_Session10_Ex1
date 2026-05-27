package org.jws_ss10_bt1.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jws_ss10_bt1.dto.CartItemDTO;
import org.jws_ss10_bt1.entity.CartItem;
import org.jws_ss10_bt1.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@Valid @RequestBody CartItemDTO dto) {
        log.info("POST /api/cart/add - received for userId={}, productId={}, quantity={}", dto.getUserId(), dto.getProductId(), dto.getQuantity());
        try {
            CartItem item = cartService.addToCart(dto);
            log.info("POST /api/cart/add - success for userId={}, productId={}", dto.getUserId(), dto.getProductId());
            return ResponseEntity.ok(item);
        } catch (Exception e) {
            log.error("POST /api/cart/add - failed for userId={}, productId={}, error={}", dto.getUserId(), dto.getProductId(), e.toString());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(@PathVariable String userId) {
        log.info("GET /api/cart/{} - requested", userId);
        List<CartItem> items = cartService.getCartByUserId(userId);
        return ResponseEntity.ok(items);
    }
}

