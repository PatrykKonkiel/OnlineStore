package repository;

import enums.GraphicCard;
import enums.Processor;
import enums.Ram;
import enums.Storage;
import model.Computer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class ProductRepositoryTest {
    private ProductRepository<Computer> repository;
    private Computer computer;

    @BeforeEach
    void setup() {
        repository = new ProductRepository<>();
        computer = new Computer("A", BigDecimal.valueOf(1000), 5,
                Processor.AMD_RYZEN_5, Ram.GB_32, Storage.GB_512, GraphicCard.RTX_4070);
    }

    @Test
    void shouldSaveProduct() {
        repository.save(computer);

        assertEquals(1L, computer.getId());
        assertTrue(repository.existById(1L));
    }

    @Test
    void shouldFindProductById() {
        repository.save(computer);

        Optional<Computer> result = repository.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(computer, result.get());
    }

    @Test
    void shouldReturnEmptyWhenProductDoesNotExist() {
        Optional<Computer> result = repository.findById(1L);
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldDeleteProduct() {
        repository.save(computer);
        repository.deleteById(1L);
        assertTrue(!repository.existById(1L));
        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void shouldReplaceExistingProduct() {
        repository.save(computer);
        Computer computer1 = new Computer("B", BigDecimal.valueOf(999),
                4, Processor.AMD_RYZEN_5, Ram.GB_8, Storage.GB_512, GraphicCard.RTX_4070);

        computer1.setId(computer.getId());
        repository.replace(computer1);

        assertEquals(computer1, repository.findById(1L).orElseThrow());
        assertEquals("B", repository.findById(1L).orElseThrow().getName());
    }

    @Test
    void shouldNotReplaceProductWhenIdDoesNotExist() {
        Computer computer1 = new Computer("B", BigDecimal.valueOf(999),
                4, Processor.AMD_RYZEN_5, Ram.GB_8, Storage.GB_512, GraphicCard.RTX_4070);
        computer1.setId(55L);
        repository.replace(computer1);
        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void shouldReturnTrueWhenProductExist() {
        repository.save(computer);
        boolean result = repository.existById(1L);
        assertTrue(result);
    }

    @Test
    void shouldReturnFalseWhenProductDoesNotExist() {
        assertFalse(repository.existById(1L));
    }

    @Test
    void shouldReturnAllProducts() {
        Computer computer1 = new Computer("B", BigDecimal.valueOf(999),
                4, Processor.AMD_RYZEN_5, Ram.GB_8, Storage.GB_512, GraphicCard.RTX_4070);
        repository.save(computer);
        repository.save(computer1);

        List<Computer> all = repository.findAll();

        assertEquals(2,all.size());
        assertTrue(all.contains(computer));
        assertTrue(all.contains(computer1));
    }
    @Test
    void shouldAssignDifferentIdToProducts(){
        Computer computer1 = new Computer("B", BigDecimal.valueOf(999),
                4, Processor.AMD_RYZEN_5, Ram.GB_8, Storage.GB_512, GraphicCard.RTX_4070);
        repository.save(computer1);
        repository.save(computer);

        assertEquals(1L,computer1.getId());
        assertEquals(2L,computer.getId());
    }
}
