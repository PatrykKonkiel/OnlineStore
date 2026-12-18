package model;


import java.math.BigDecimal;
import java.util.*;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public void addItem(CartItem cartItem) {
        Optional<CartItem> existing = findItem(cartItem.getProduct());
        if (existing.isPresent()) {
            existing.get().increaseQuantity(cartItem.getQuantity());
        } else {
            items.add(cartItem);
        }
    }

    public void removeItem(CartItem cartItem) {
        items.remove(cartItem);
    }

    public Optional<CartItem> findItem(Product product) {
        return items.stream()
                .filter(item -> item.getProduct() == product)
                .findFirst();
    }

    public BigDecimal calculateTotalPrice() {
        return items.stream()
                .map(CartItem::totalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public int getQuantity(Product product) {
        return findItem(product).map(CartItem::getQuantity).orElse(0);
    }

    public List<CartItem> getItems() {
        return List.copyOf(items);
    }

    public void clear() {
        items.clear();
    }
}
