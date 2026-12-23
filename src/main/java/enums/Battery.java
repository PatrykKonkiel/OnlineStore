package enums;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public enum Battery implements ConfigOption {
    MAH_4000("4000", BigDecimal.ZERO),
    MAH_5000("5000", BigDecimal.valueOf(150)),
    MAH_6000("6000", BigDecimal.valueOf(200));

    private final String mah;
    private final BigDecimal additionalPrice;

    Battery(String mah, BigDecimal additionalPrice) {
        this.mah = mah;
        this.additionalPrice = additionalPrice;
    }

    @Override
    public String getDisplayName() {
        return mah;
    }

    @Override
    public BigDecimal additionalPrice() {
        return additionalPrice;
    }
}
