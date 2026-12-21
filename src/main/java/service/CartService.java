package service;

import enums.PromoCode;
import exception.EmptyCartException;
import exception.OutOfStockException;
import model.*;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Service for managing shopping cart
 */
@RequiredArgsConstructor
public class CartService {
    private final ProductFacade productFacade;
    private final OrderProcessor orderProcessor;
    private final Cart cart = new Cart();
    private final OrderService orderService;

    /**
     * Adds product from store to cart after checking quantity of products
     * @param type product class
     * @param productId id of product
     * @param quantity requested quantity
     */
    public void addToCart(Class<? extends Product> type, Long productId, int quantity) {
        if (productId == null) {
            throw new IllegalArgumentException("Id cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity cannot be negative or zero");
        }
        Product product = productFacade.get(type, productId);
        checkStock(product, quantity);
        cart.addItem(new CartItem(product, quantity));
    }

    /**
     * Adds configured product to cart after checking quantity of products
     * @param product configured product
     * @param quantity requested quantity
     */
    public void addConfiguredToCart(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity cannot be negative or zero");
        }
        Product base = productFacade.get(product.getClass(), product.getId());
        checkStock(product, quantity);
        cart.addItem(new CartItem(product, quantity));
    }

    /**
     * Verifies that the quantity of requested product does not exceed available quantity of product
     * @param product product to check
     * @param quantity requested quantity
     */
    private void checkStock(Product product, int quantity) {
        int sum = cart.getItems().stream().filter(cartItem -> cartItem.getProduct().getClass() == product.getClass()
                        && cartItem.getProduct().getId().equals(product.getId())).
                mapToInt(CartItem::getQuantity)
                .sum();
        if (quantity > product.getAvailableQuantity() - sum) {
            throw new OutOfStockException(product.getName());
        }
    }

    /**
     * Removes product from cart by its position on the list
     * @param position position of product on the list
     */
    public void removeFromCart(int position) {
        List<CartItem> items = cart.getItems();
        if (position < 1 || position > items.size()) {
            throw new IllegalArgumentException("There is no item on the list");
        }
        CartItem cartItem = items.get(position - 1);
        cart.removeItem(cartItem);
    }

    /**
     * Applies promo code to the cart
     * @param code promo code
     */
    public void applyPromoCode(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Promo code cannot be empty");
        }
        PromoCode promoCode = PromoCode.from(code).orElseThrow(() -> new IllegalArgumentException("Invalid promo code"));
        cart.applyPromoCode(promoCode);
    }

    /**
     * Returns total price of the cart
     * @return total price calculated by cart
     */
    public BigDecimal getTotalPrice() {
        return cart.calculateTotalPrice();
    }

    /**
     * Returns list of items currently in cart
     * @return list of cart items
     */
    public List<CartItem> viewCart() {
        return cart.getItems();
    }

    /**
     * Creates order from cart, clears the cart and processes the order asynchronously
     * Order is then saved
     * @param orderId id of order
     * @param client client placing order
     * @return future holding the processed and saved order
     */
    public CompletableFuture<Order> placeOrder(Long orderId, Client client) {
        if (orderId == null || client == null) {
            throw new IllegalArgumentException("Order id and client cannot be null");
        }
        if (cart.getItems().isEmpty()) {
            throw new EmptyCartException();
        }
        Order order = new Order(orderId, client, cart.getItems(), cart.calculateSubTotalPrice());
        cart.clear();
        return orderProcessor.processAsyncOrder(order)
                .thenApply(processed -> {
                    orderService.add(processed);
                    return processed;
                });
    }
}
