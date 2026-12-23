package model;


import enums.PromoCode;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

/**
 * Shopping cart holding items and an optional promo code
 */
public class Cart {
    private final List<CartItem> items = new ArrayList<>();
    private PromoCode promoCode;

    /**
     * Adds item to the cart
     * If product is already in cart the quantity increases
     *
     * @param cartItem item to add
     */
    public void addItem(CartItem cartItem) {
        Optional<CartItem> existing = findItem(cartItem.getProduct());
        if (existing.isPresent()) {
            existing.get().increaseQuantity(cartItem.getQuantity());
        } else {
            items.add(cartItem);
        }
    }

    /**
     * Removes item from cart
     *
     * @param cartItem cart item to remove
     */
    public void removeItem(CartItem cartItem) {
        items.remove(cartItem);
    }

    /**
     * Finds item by product
     *
     * @param product product to look for
     * @return item
     */
    public Optional<CartItem> findItem(Product product) {
        return items.stream()
                .filter(item -> item.getProduct() == product)
                .findFirst();
    }

    /**
     * Calculates the price of all items before promo code discount
     *
     * @return price of all items without discount
     */
    private BigDecimal calculateSubTotalPrice() {
        return items.stream()
                .map(CartItem::totalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Sets promo code
     *
     * @param promoCode promo code
     */
    public void applyPromoCode(PromoCode promoCode) {
        this.promoCode = promoCode;
    }

    /**
     * Calculates price after promo code discount
     *
     * @return total price with promo code applied or full price if promo code was not applied
     */
    public BigDecimal calculateTotalPrice() {
        BigDecimal subtotal = calculateSubTotalPrice();
        if (promoCode == null) {
            return subtotal;
        }
        BigDecimal discount = subtotal.multiply(BigDecimal.valueOf(promoCode.getPercent()))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return subtotal.subtract(discount);
    }

    /**
     * Returns item in the cart
     *
     * @return copy of items list
     */
    public List<CartItem> getItems() {
        return List.copyOf(items);
    }

    /**
     * Removes all items and promo code
     */
    public void clear() {
        items.clear();
        promoCode = null;

    }
}
