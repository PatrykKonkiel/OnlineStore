package enums;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public enum Accessory implements ConfigOption {
    CASE("case", BigDecimal.valueOf(20)),
    CHARGER("charger", BigDecimal.valueOf(10)),
    HEADPHONES("headphones", BigDecimal.valueOf(15));

    private final String description;
    private final BigDecimal additionalPrice;

    Accessory(String description, BigDecimal additionalPrice) {
        this.description = description;
        this.additionalPrice = additionalPrice;
    }

    @Override
    public String getDisplayName() {
        return description;
    }

    @Override
    public BigDecimal additionalPrice() {
        return additionalPrice;
    }
}
