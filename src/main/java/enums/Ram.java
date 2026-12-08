package enums;

import lombok.Getter;

import java.math.BigDecimal;
@Getter
public enum Ram {
    GB_8(8, BigDecimal.ZERO),
    GB_16(16, BigDecimal.valueOf(250)),
    GB_32(32, BigDecimal.valueOf(700)),
    GB_64(64, BigDecimal.valueOf(1600));

    private final int size;
    private final BigDecimal additionalPrice;

    Ram(int size, BigDecimal additionalPrice) {
        this.size = size;
        this.additionalPrice = additionalPrice;
    }
}
