package model;

import enums.GraphicCard;
import enums.Processor;
import enums.Ram;
import enums.Storage;
import exception.MissingComponentsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ComputerTest {

    private Computer computer;

    @BeforeEach
    void setup() {
        computer = new Computer("B", BigDecimal.valueOf(999),
                1, Processor.AMD_RYZEN_5, Ram.GB_8, Storage.GB_512, GraphicCard.RTX_4070);
    }

    @Test
    void shouldAddComponentPriceToFinalPrice() {
        BigDecimal expected = BigDecimal.valueOf(999)
                .add(Processor.AMD_RYZEN_5.getAdditionalPrice())
                .add(Ram.GB_8.getAdditionalPrice())
                .add(Storage.GB_512.additionalPrice())
                .add(GraphicCard.RTX_4070.additionalPrice());
        assertEquals(0, expected.compareTo(computer.finalPrice()));
    }

    @Test
    void shouldThrowWhenComponentIsNull() {
        assertThrows(MissingComponentsException.class, () -> new Computer("B", BigDecimal.valueOf(999),
                1, null, Ram.GB_8, Storage.GB_512, GraphicCard.RTX_4070));
        assertThrows(MissingComponentsException.class, () -> new Computer("B", BigDecimal.valueOf(999),
                1, Processor.AMD_RYZEN_5, null, Storage.GB_512, GraphicCard.RTX_4070));
        assertThrows(MissingComponentsException.class,()->new Computer("B", BigDecimal.valueOf(999),
                1, Processor.AMD_RYZEN_5, Ram.GB_8, null, GraphicCard.RTX_4070));
        assertThrows(MissingComponentsException.class,()->new Computer("B", BigDecimal.valueOf(999),
                1, Processor.AMD_RYZEN_5, Ram.GB_8, Storage.GB_512, null));

    }
}
