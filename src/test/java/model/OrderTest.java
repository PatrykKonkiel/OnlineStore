package model;

import enums.OrderStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.internal.matchers.Or;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
public class OrderTest {
    @Mock
    private Client client;
    @Mock
    private CartItem cartItem;
    private List<CartItem> items;
    private Order order;

    @BeforeEach
    void setup(){
        items = List.of(cartItem);
        order = new Order(client, items, BigDecimal.valueOf(100));
    }
    @Test
    void shouldCalculateSubtotal() {
        when(cartItem.totalPrice()).thenReturn(BigDecimal.valueOf(100));

        BigDecimal subtotal = order.getSubtotal();

        assertEquals(BigDecimal.valueOf(100), subtotal);
    }

    @Test
    void shouldChangeOrderStatus() {
        order.changeStatus(OrderStatus.NEW);
        assertEquals(OrderStatus.NEW, order.getStatus());
    }

    @Test
    void shouldCalculateDiscount() {
        when(cartItem.totalPrice()).thenReturn(BigDecimal.valueOf(125));

        BigDecimal discount = order.getDiscount();

        assertEquals(BigDecimal.valueOf(25), discount);
    }

    @Test
    void shouldThrowWhenClientIsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Order(null, items, BigDecimal.valueOf(100)));
    }

    @Test
    void shouldThrowWhenCartListIsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Order(client, null, BigDecimal.valueOf(100)));
    }
}
