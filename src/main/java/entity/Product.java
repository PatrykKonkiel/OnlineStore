package entity;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
public abstract class Product {
    private final long id;
    private String name;
    private BigDecimal price;
    @Setter
    private int availableQuantity;

    public Product(long id, String name, BigDecimal price, int availableQuantity) {
        validate(price, availableQuantity);
        this.id = id;
        this.name = name;
        this.price = price;
        this.availableQuantity = availableQuantity;
    }

    public void validate(BigDecimal price, int availableQuantity) {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        if (availableQuantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
    }
    public BigDecimal finalPrice(){
        return price;
    }

}
