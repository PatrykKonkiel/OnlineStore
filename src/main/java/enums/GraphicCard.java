package enums;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public enum GraphicCard implements ConfigOption {
    INTEGRATED("Integrated card", BigDecimal.ZERO),
    RTX_4070("NVIDIA RTX 4070", BigDecimal.valueOf(2000)),
    RTX_4070_TI("NVIDIA RTX 4070 Ti", BigDecimal.valueOf(3500)),
    RTX_4080("NVIDIA RTX 4080", BigDecimal.valueOf(5500)),
    RTX_4090("NVIDIA RTX 4090", BigDecimal.valueOf(7500));

    private final String description;
    private final BigDecimal additionalPrice;

    GraphicCard(String description, BigDecimal additionalPrice) {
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
