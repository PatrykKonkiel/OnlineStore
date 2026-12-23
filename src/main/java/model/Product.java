package model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@ToString
@Getter
public abstract class Product {
    @Setter
    private Long id;
    private String name;
    private BigDecimal price;
    @Setter
    private volatile int availableQuantity;

    public Product(String name, BigDecimal price, int availableQuantity) {
        validate(price, availableQuantity);
        this.name = name;
        this.price = price;
        this.availableQuantity = availableQuantity;
    }

    private void validate(BigDecimal price, int availableQuantity) {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        if (availableQuantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
    }

    public BigDecimal finalPrice() {
        return price;
    }

    public String descripiton() {
        return getClass().getSimpleName() + " " + name;
    }

}
