package service;

import model.*;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
public class CartService {
    private final ProductFacade productFacade;
    private final OrderProcessor orderProcessor;
    private final Cart cart = new Cart();

    public void addToCart(Class<? extends Product> type, Long productId, int quantity) {
        if (productId == null) {
            throw new IllegalArgumentException("Id cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity cannot be negative or zero");
        }
        Product product = productFacade.get(type, productId);
        int requestedAmount = cart.getQuantity(product) + quantity;
        if (requestedAmount > product.getAvailableQuantity()) {
            throw new IllegalArgumentException("There is not enough stock");
        }
        product.setAvailableQuantity(product.getAvailableQuantity() - quantity);
        productFacade.update(product, product.getId());
        cart.addItem(new CartItem(product, quantity));
    }

    public void removeFromCart(int position) {
        List<CartItem> items = cart.getItems();
        if (position < 1 || position > items.size()) {
            throw new IllegalArgumentException("There is no item on the list");
        }
        CartItem cartItem = items.get(position - 1);
        Product product = cartItem.getProduct();
        product.setAvailableQuantity(product.getAvailableQuantity() + cartItem.getQuantity());
        cart.removeItem(cartItem);
    }

    public BigDecimal getTotalPrice() {
        return cart.calculateTotalPrice();
    }

    public List<CartItem> viewCart() {
        return cart.getItems();
    }

    public Order placeOrder(Long orderId, Client client) {
        if (orderId == null || client == null) {
            throw new IllegalArgumentException("Order id and client cannot be null");
        }
        if (cart.getItems().isEmpty()) {
            throw new IllegalArgumentException("Cart cannot be empty");
        }
        Order order = new Order(orderId, client, cart.getItems(), cart.calculateTotalPrice());
        orderProcessor.processOrder(order);
        cart.clear();
        return order;
    }
}
