package service;

import entity.Cart;
import entity.CartItem;
import entity.Product;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
public class CartService {
    private final ProductService productService;
    private final Cart cart = new Cart();

    public void addToCart(Long productId, int quantity) {
        if (productId == null) {
            throw new IllegalArgumentException("Id cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity cannot be negative or zero");
        }
        Product product = productService.get(productId);
        int requestedAmount = cart.getQuantity(productId) + quantity;
        if (requestedAmount > product.getAvailableQuantity()) {
            throw new IllegalArgumentException("There is not enough stock");
        }
        cart.addItem(new CartItem(product, quantity));
    }

    public void removeFromCart(Long productId) {
        if (productId == null) {
            throw new IllegalArgumentException("Product id cannot be null");
        }
        cart.removeItem(productId);
    }

    public BigDecimal getTotalPrice() {
        return cart.calculateTotalPrice();
    }

    public List<CartItem> viewCart() {
        return cart.getItems();
    }

    public BigDecimal placeOrder() {
        cart.getItems().forEach(cartItem -> {
            Product product = productService.get(cartItem.getProduct().getId());
            product.setAvailableQuantity(product.getAvailableQuantity() - cartItem.getQuantity());
            productService.update(product);
        });
        BigDecimal totalPrice = cart.calculateTotalPrice();
        cart.clear();
        return totalPrice;
    }
}
