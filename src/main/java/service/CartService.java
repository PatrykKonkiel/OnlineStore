package service;

import exception.EmptyCartException;
import exception.OutOfStockException;
import model.*;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
public class CartService {
    private final ProductFacade productFacade;
    private final OrderProcessor orderProcessor;
    private final Cart cart = new Cart();
    private final OrderService orderService;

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
            throw new OutOfStockException(product.getName());
        }
        product.setAvailableQuantity(product.getAvailableQuantity() - quantity);
        productFacade.update(product, product.getId());
        cart.addItem(new CartItem(product, quantity));
    }

    public void removeFromCart(int position) {
        List<CartItem> items = cart.getItems();
        if (position < 1 || position > items.size()) {
            throw new EmptyCartException();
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
            throw new EmptyCartException();
        }
        Order order = new Order(orderId, client, cart.getItems(), cart.calculateTotalPrice());
        orderProcessor.processOrder(order);
        orderService.add(order);
        cart.clear();
        return order;
    }
}
