package repository;

import enums.GraphicCard;
import enums.Processor;
import enums.Ram;
import enums.Storage;
import model.Computer;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class ComputerRepositoryTest {
    @Test
    void shouldStoreOnlyComputerProducts(){
        ProductRepository<Computer> repository = new ComputerRepository();

        Computer computer = new Computer("B", BigDecimal.valueOf(999),
                4, Processor.AMD_RYZEN_5, Ram.GB_8, Storage.GB_512, GraphicCard.RTX_4070);
        repository.save(computer);
        assertInstanceOf(Computer.class,repository.findAll().get(0));

    }
}
