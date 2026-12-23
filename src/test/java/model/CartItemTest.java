package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
public class CartItemTest {
    @Mock
    private Product product;


    @Test
    void shouldCreateItem() {
        CartItem cartItem = new CartItem(product, 2);
        assertSame(product, cartItem.getProduct());
        assertEquals(2, cartItem.getQuantity());
    }

    @Test
    void shouldRejectNullProduct() {
        assertThrows(IllegalArgumentException.class, () -> new CartItem(null, 2));
    }

    @Test
    void shouldRejectNegativeQuantity() {
        assertThrows(IllegalArgumentException.class, () -> new CartItem(product, -1));
    }

    @Test
    void shouldCalculateTotalPrice() {
        when(product.finalPrice()).thenReturn(BigDecimal.valueOf(20.00));
        CartItem cartItem = new CartItem(product, 2);
        assertEquals(0, BigDecimal.valueOf(40).compareTo(cartItem.totalPrice()));
    }

    @Test
    void shouldIncreaseQuantity() {
        CartItem cartItem = new CartItem(product, 5);
        cartItem.increaseQuantity(3);
        assertEquals(8, cartItem.getQuantity());
    }
}
