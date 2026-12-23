package enums;

import lombok.Getter;

import java.util.Arrays;
import java.util.Optional;

@Getter
public enum PromoCode {

    XMAS(15),
    SAVE(10);

    private final int percent;

    PromoCode(int percent) {
        this.percent = percent;
    }

    public static Optional<PromoCode> from(String text) {
        return Arrays.stream(values())
                .filter(promoCode -> promoCode.name().equalsIgnoreCase(text.trim()))
                .findFirst();
    }

}
