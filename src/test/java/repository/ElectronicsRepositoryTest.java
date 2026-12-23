package repository;

import model.Electronics;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class ElectronicsRepositoryTest {
    @Test
    void shouldStoreOnlyElectronicsProducts(){
        ProductRepository<Electronics> repository = new ElectronicsRepository();
        Electronics electronics = new Electronics("A", BigDecimal.valueOf(5),5);
        repository.save(electronics);
        assertInstanceOf(Electronics.class,repository.findAll().get(0));
    }
}
