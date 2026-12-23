package enums;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public enum PhoneColor implements ConfigOption {
    BLACK("black", BigDecimal.valueOf(10)),
    WHITE("white", BigDecimal.ZERO),
    BLUE("blue", BigDecimal.valueOf(20)),
    RED("red", BigDecimal.valueOf(10)),
    GREEN("green", BigDecimal.valueOf(25));

    private final String color;
    private final BigDecimal additionalPrice;

    PhoneColor(String color, BigDecimal additionalPrice) {
        this.color = color;
        this.additionalPrice = additionalPrice;
    }

    @Override
    public String getDisplayName() {
        return color;
    }

    @Override
    public BigDecimal additionalPrice() {
        return additionalPrice;
    }
}
