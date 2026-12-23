package service;

import enums.GraphicCard;
import enums.Processor;
import enums.Ram;
import enums.Storage;
import exception.ProductNotFoundException;
import model.Computer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @Mock
    private ProductRepository<Computer> repository;
    @InjectMocks
    private ProductService<Computer> service;
    private Computer computer;

    @BeforeEach
    void setup(){
        computer = new Computer("B", BigDecimal.valueOf(999),
                4, Processor.AMD_RYZEN_5, Ram.GB_8, Storage.GB_512, GraphicCard.RTX_4070);
    }
    @Test
    void shouldSaveNewProduct(){
        service.add(computer);
        verify(repository).save(computer);
    }
    @Test
    void shouldThrowWhenIdAlreadyExist(){
        computer.setId(1L);
        when(repository.existById(1L)).thenReturn(true);
        assertThrows(IllegalArgumentException.class,()->service.add(computer));
    }
    @Test
    void shouldThrownWhenAddingNull(){
        assertThrows(IllegalArgumentException.class,()->service.add(null));
    }
    @Test
    void shouldDeleteExistingProduct(){
        when(repository.existById(1L)).thenReturn(true);

        service.delete(1L);

        verify(repository).deleteById(1L);
    }
    @Test
    void shouldThrowWhenDeletingMissingProduct(){
        when(repository.existById(1L)).thenReturn(false);

        assertThrows(ProductNotFoundException.class,()->service.delete(1L));
    }
    @Test
    void shouldUpdateProductAndSetId(){
        when(repository.existById(1L)).thenReturn(true);

        service.update(computer,1L);

        assertEquals(1L,computer.getId());
        verify(repository).replace(computer);
    }
    @Test
    void shouldThrownWhenUpdatingMissingProduct(){
        when(repository.existById(1L)).thenReturn(false);

        assertThrows(ProductNotFoundException.class,()->service.update(computer,1L));
    }
    @Test
    void shouldThrowWhenProductNotFound(){
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class,()->service.get(1L));
    }
    @Test
    void shouldReturnAllProduct(){
        when(repository.findAll()).thenReturn(List.of(computer));

        assertEquals(List.of(computer),service.getAll());
    }
}
