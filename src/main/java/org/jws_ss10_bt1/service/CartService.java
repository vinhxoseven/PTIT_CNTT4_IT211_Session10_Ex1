package org.jws_ss10_bt1.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jws_ss10_bt1.dto.CartItemDTO;
import org.jws_ss10_bt1.entity.CartItem;
import org.jws_ss10_bt1.repository.CartItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CartService {

    private final CartItemRepository repository;

    public CartItem addToCart(CartItemDTO dto) {
        log.info("addToCart request: userId={}, productId={}, quantity={}", dto.getUserId(), dto.getProductId(), dto.getQuantity());

        if (dto.getQuantity() == null || dto.getQuantity() <= 0) {
            log.warn("Invalid quantity attempt: userId={}, productId={}, quantity={}", dto.getUserId(), dto.getProductId(), dto.getQuantity());
            throw new IllegalArgumentException("quantity must be > 0");
        }

        repository.findByUserIdAndProductId(dto.getUserId(), dto.getProductId())
                .ifPresentOrElse(existing -> {
                    int newQty = existing.getQuantity() + dto.getQuantity();
                    existing.setQuantity(newQty);
                    repository.save(existing);
                    log.info("Updated cart item: userId={}, productId={}, newQuantity={}", existing.getUserId(), existing.getProductId(), existing.getQuantity());
                }, () -> {
                    CartItem item = new CartItem(null, dto.getUserId(), dto.getProductId(), dto.getQuantity());
                    repository.save(item);
                    log.info("Created cart item: userId={}, productId={}, quantity={}", item.getUserId(), item.getProductId(), item.getQuantity());
                });

        return repository.findByUserIdAndProductId(dto.getUserId(), dto.getProductId()).orElse(null);
    }

    public List<CartItem> getCartByUserId(String userId) {
        log.info("Fetching cart for userId={}", userId);
        List<CartItem> items = repository.findByUserId(userId);
        log.info("Found {} items for userId={}", items.size(), userId);
        return items;
    }

    public CartItem create(CartItem item) {
        return repository.save(item);
    }

    public CartItem read(Long id) {
        return repository.findById(id).orElse(null);
    }

    public CartItem update(Long id, CartItem item) {
        item.setId(id);
        return repository.save(item);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}

