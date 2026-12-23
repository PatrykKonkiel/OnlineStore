package model;

import enums.Accessory;
import enums.Battery;
import enums.PhoneColor;
import exception.MissingComponentsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SmartphoneTest {
    private Smartphone smartphone;

    @BeforeEach
    void setup() {
        smartphone = new Smartphone("A", BigDecimal.valueOf(999),
                1, Accessory.CHARGER, Battery.MAH_4000, PhoneColor.BLACK);
    }

    @Test
    void shouldAddComponentPriceToFinalPrice() {
        BigDecimal expected = BigDecimal.valueOf(999).add(Accessory.CHARGER.getAdditionalPrice())
                .add(Battery.MAH_4000.getAdditionalPrice())
                .add(PhoneColor.BLACK.getAdditionalPrice());
        assertEquals(0, smartphone.finalPrice().compareTo(expected));
    }

    @Test
    void shouldThrowWhenComponentIsNull() {
        assertThrows(MissingComponentsException.class, () -> new Smartphone("A", BigDecimal.valueOf(999),
                1, null, Battery.MAH_4000, PhoneColor.BLACK));
        assertThrows(MissingComponentsException.class, () -> new Smartphone("A", BigDecimal.valueOf(999),
                1, Accessory.CHARGER, null, PhoneColor.BLACK));
        assertThrows(MissingComponentsException.class, () -> new Smartphone("A", BigDecimal.valueOf(999),
                1, Accessory.CHARGER, Battery.MAH_4000, null));
    }
}
