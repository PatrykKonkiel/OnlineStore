package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProductTest {

    private static class TestProduct extends Product {
        TestProduct(String name, BigDecimal price, int quantity) {
            super(name, price, quantity);
        }
    }
    private Product product;
    @BeforeEach
    void setup(){
        product = new TestProduct("A",BigDecimal.valueOf(1000),5);
    }

    @Test
    void shouldThrowWhenPriceIsNegative(){
        assertThrows(IllegalArgumentException.class,()->new TestProduct("A",null,5));
    }
    @Test
    void shouldThrowWhenQuantityIsNegative(){
        assertThrows(IllegalArgumentException.class,()->new TestProduct("A",BigDecimal.valueOf(50),-1));
    }
    @Test
    void shouldReturnFinalPrice(){
        assertEquals(BigDecimal.valueOf(1000),product.finalPrice());
    }
}
