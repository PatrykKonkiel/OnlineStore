package enums;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public enum Processor implements ConfigOption {
    INTEL_I5("Intel Core i5", BigDecimal.ZERO),
    INTEL_I7("Intel Core i7", BigDecimal.valueOf(600)),
    INTEL_I9("Intel Core i9", BigDecimal.valueOf(1500)),
    AMD_RYZEN_5("AMD Ryzen 5", BigDecimal.ZERO),
    AMD_RYZEN_7("AMD Ryzen 7", BigDecimal.valueOf(550));

    private final String displayName;
    private final BigDecimal additionalPrice;

    Processor(String displayName, BigDecimal additionalPrice) {
        this.displayName = displayName;
        this.additionalPrice = additionalPrice;
    }

    @Override
    public BigDecimal additionalPrice() {
        return additionalPrice;
    }
}
