package entity;

import lombok.Getter;

import java.math.BigDecimal;
import java.util.*;

@Getter
public class Cart {
    private final Map<Long, CartItem> items = new LinkedHashMap<>();

    public void addItem(CartItem cartItem) {
        Long id = cartItem.getProduct().getId();
        CartItem existing = items.get(id);
        if (existing != null) {
            existing.increaseQuantity(cartItem.getQuantity());
        } else {
            items.put(id, cartItem);
        }
    }

    public void removeItem(Long productId) {
        items.remove(productId);
    }

    public Optional<CartItem> findItem(Long productId) {
        return Optional.ofNullable(items.get(productId));
    }

    public BigDecimal calculateTotalPrice() {
        return items.values().stream()
                .map(CartItem::totalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public int getQuantity(Long productId) {
        return items.get(productId).getQuantity();
    }

    public List<CartItem> getItems() {
        return List.copyOf(items.values());
    }

    public void clear() {
        items.clear();
    }
}
