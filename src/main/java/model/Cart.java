package model;


import enums.PromoCode;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();
    private PromoCode promoCode;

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

    public void applyPromoCode(PromoCode promoCode) {
        this.promoCode = promoCode;
    }

    public BigDecimal calculateSubTotalPrice(){
        BigDecimal subtotal = calculateTotalPrice();
        if (promoCode == null){
            return subtotal;
        }
        BigDecimal discount = subtotal.multiply(BigDecimal.valueOf(promoCode.getPercent()))
                .divide(BigDecimal.valueOf(100),2, RoundingMode.HALF_UP);
        return subtotal.subtract(discount);
    }

    public int getQuantity(Product product) {
        return findItem(product).map(CartItem::getQuantity).orElse(0);
    }

    public List<CartItem> getItems() {
        return List.copyOf(items);
    }

    public void clear() {
        items.clear();
        promoCode = null;

    }
}
