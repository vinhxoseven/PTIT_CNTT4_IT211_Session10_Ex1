package org.jws_ss10_bt1.repository;

import org.jws_ss10_bt1.entity.CartItem;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryCartItemRepository implements CartItemRepository {

    private final Map<Long, CartItem> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public CartItem save(CartItem item) {
        if (item.getId() == null) {
            long id = idGenerator.getAndIncrement();
            item.setId(id);
        }
        store.put(item.getId(), item);
        return item;
    }

    @Override
    public Optional<CartItem> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Optional<CartItem> findByUserIdAndProductId(String userId, String productId) {
        return store.values().stream()
                .filter(i -> i.getUserId().equals(userId) && i.getProductId().equals(productId))
                .findFirst();
    }

    @Override
    public List<CartItem> findByUserId(String userId) {
        List<CartItem> result = new ArrayList<>();
        for (CartItem item : store.values()) {
            if (item.getUserId().equals(userId)) {
                result.add(item);
            }
        }
        return result;
    }

    @Override
    public List<CartItem> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(store.values()));
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }
}

