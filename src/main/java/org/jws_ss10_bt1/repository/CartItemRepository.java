package org.jws_ss10_bt1.repository;

import org.jws_ss10_bt1.entity.CartItem;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository {
    CartItem save(CartItem item);
    Optional<CartItem> findById(Long id);
    Optional<CartItem> findByUserIdAndProductId(String userId, String productId);
    List<CartItem> findByUserId(String userId);
    List<CartItem> findAll();
    void deleteById(Long id);
}

