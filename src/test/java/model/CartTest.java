package model;

import enums.PromoCode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
public class CartTest {

    private Cart cart;
    @Mock
    private Product computer;
    @Mock
    private Product smartphone;
    @BeforeEach
    void setup(){
        cart = new Cart();
    }
    @Test
    void shouldAddItem() {
        cart.addItem(new CartItem(computer, 3));
        cart.addItem(new CartItem(smartphone, 3));
        assertEquals(2, cart.getItems().size());
    }

    @Test
    void shouldIncreaseQuantityIfProductExist() {
        cart.addItem(new CartItem(computer, 3));
        cart.addItem(new CartItem(computer, 3));

        assertEquals(1, cart.getItems().size());
        assertEquals(6, cart.getItems().get(0).getQuantity());
    }

    @Test
    void shouldRemoveItem(){
        CartItem cartItem = new CartItem(computer,1);
        cart.addItem(cartItem);
        cart.removeItem(cartItem);

        assertTrue(cart.getItems().isEmpty());
    }
    @Test
     void shouldFindItemByProduct(){
        CartItem cartItem = new CartItem(computer,1);
        cart.addItem(cartItem);
        assertSame(cartItem,cart.findItem(computer).orElseThrow());
    }
    @Test
    void shouldNotFindItemByProduct(){
        cart.addItem(new CartItem(computer,5));
        assertTrue(cart.findItem(smartphone).isEmpty());
    }
    @Test
    void shouldCalculateTotalPrice(){
        when(computer.finalPrice()).thenReturn(BigDecimal.valueOf(10));
        when(smartphone.finalPrice()).thenReturn(BigDecimal.valueOf(20));
        cart.addItem(new CartItem(computer,2));
        cart.addItem(new CartItem(smartphone,2));
        assertEquals(BigDecimal.valueOf(60),cart.calculateTotalPrice());
    }
    @Test
    void shouldApplyPromoCode(){
        PromoCode promoCode = PromoCode.XMAS;
        cart.addItem(new CartItem(computer,1));
        when(computer.finalPrice()).thenReturn(BigDecimal.valueOf(100));
        cart.applyPromoCode(promoCode);

        BigDecimal expected = BigDecimal.valueOf(100 - promoCode.getPercent()).setScale(2);

        assertEquals(expected, cart.calculateTotalPrice());
    }
    @Test
    void shouldClearCartAndPromoCode(){
        cart.addItem(new CartItem(computer,1));
        cart.applyPromoCode(PromoCode.XMAS);
        when(computer.finalPrice()).thenReturn(BigDecimal.valueOf(100));

        cart.clear();
        assertTrue(cart.getItems().isEmpty());
        cart.addItem(new CartItem(computer,1));

        assertEquals(BigDecimal.valueOf(100),cart.calculateTotalPrice());
    }

}
