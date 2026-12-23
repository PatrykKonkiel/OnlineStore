package repository;

import enums.Accessory;
import enums.Battery;
import enums.PhoneColor;
import model.Smartphone;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class SmartphoneRepositoryTest {
    @Test
    void shouldStoreOnlySmartphoneProducts(){
        ProductRepository<Smartphone> repository = new SmartphoneRepository();
        Smartphone smartphone = new Smartphone("A", BigDecimal.valueOf(50),5,
                Accessory.CHARGER, Battery.MAH_4000, PhoneColor.BLACK);
        repository.save(smartphone);
        assertInstanceOf(Smartphone.class,repository.findAll().get(0));
    }
}
