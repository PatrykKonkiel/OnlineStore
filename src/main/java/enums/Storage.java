package enums;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public enum Storage implements ConfigOption {
    GB_256("256", BigDecimal.ZERO),
    GB_512("512", BigDecimal.valueOf(200)),
    TB_1("1024", BigDecimal.valueOf(450)),
    TB_2("2048", BigDecimal.valueOf(1000));

    private final String size;
    private final BigDecimal additionalPrice;

    Storage(String size, BigDecimal additionalPrice) {
        this.size = size;
        this.additionalPrice = additionalPrice;
    }

    @Override
    public String getDisplayName() {
        return size;
    }

    @Override
    public BigDecimal additionalPrice() {
        return additionalPrice;
    }
}
