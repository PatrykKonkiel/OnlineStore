package service;

import enums.*;
import model.Computer;
import model.Electronics;
import model.Product;
import model.Smartphone;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductFacadeTest {
    @Mock
    private ComputerService computerService;
    @Mock
    private SmartphoneService smartphoneService;
    @Mock
    private ElectronicsService electronicsService;
    @Mock
    private Computer computer;
    @Mock
    private Smartphone smartphone;
    @Mock
    private Electronics electronics;
    @InjectMocks
    private ProductFacade productFacade;

    @Test
    void shouldAddToMatchingService() {
        productFacade.add(computer);
        productFacade.add(smartphone);
        productFacade.add(electronics);

        verify(computerService).add(computer);
        verify(smartphoneService).add(smartphone);
        verify(electronicsService).add(electronics);
    }

    @Test
    void shouldUpdateInMatchingService() {
        productFacade.update(computer, 1L);
        productFacade.update(smartphone, 1L);
        productFacade.update(electronics, 1L);

        verify(computerService).update(computer, 1L);
        verify(smartphoneService).update(smartphone, 1L);
        verify(electronicsService).update(electronics, 1L);
    }

    @Test
    void shouldGetFromMatchingService() {
        when(computerService.get(1L)).thenReturn(computer);
        when(smartphoneService.get(1L)).thenReturn(smartphone);
        when(electronicsService.get(1L)).thenReturn(electronics);

        assertSame(computer, productFacade.get(Computer.class, 1L));
        assertSame(smartphone, productFacade.get(Smartphone.class, 1L));
        assertSame(electronics, productFacade.get(Electronics.class, 1L));
    }

    @Test
    void shouldReturnAllProducts() {
        when(computerService.getAll()).thenReturn(List.of(computer));
        when(smartphoneService.getAll()).thenReturn(List.of(smartphone));
        when(electronicsService.getAll()).thenReturn(List.of(electronics));

        assertEquals(List.of(computer, smartphone, electronics), productFacade.getAll());
    }

    @Test
    void shouldThrowWhenProductIsNull() {
        assertThrows(IllegalArgumentException.class, () -> productFacade.add(null));
        assertThrows(IllegalArgumentException.class, () -> productFacade.update(null, 1L));
    }

    @Test
    void shouldThrownWhenTypeIsUnsupported() {
        Product unknown = mock(Product.class);

        assertThrows(IllegalArgumentException.class, () -> productFacade.add(unknown));
        assertThrows(IllegalArgumentException.class, () -> productFacade.update(unknown, 1L));
        assertThrows(IllegalArgumentException.class, () -> productFacade.get(Product.class, 1));
        assertThrows(IllegalArgumentException.class, () -> productFacade.delete(Product.class, 1L));
    }

    @Test
    void shouldDelegateComputerConfiguration() {
        when(computerService.configure(1L, Processor.AMD_RYZEN_5, Ram.GB_8, Storage.GB_512, GraphicCard.RTX_4070))
                .thenReturn(computer);

        assertSame(computer, productFacade.configuredComputer(1L, Processor.AMD_RYZEN_5, Ram.GB_8, Storage.GB_512, GraphicCard.RTX_4070));
    }

    @Test
    void shouldDelegateSmartphoneConfiguration() {
        when(smartphoneService.configured(1L, Accessory.CHARGER, Battery.MAH_4000, PhoneColor.BLACK)).thenReturn(smartphone);

        assertSame(smartphone, productFacade.configuredSmartphone(1L, Accessory.CHARGER, Battery.MAH_4000, PhoneColor.BLACK));
    }
}
