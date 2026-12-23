package service;

import enums.GraphicCard;
import enums.Processor;
import enums.Ram;
import enums.Storage;
import exception.EmptyCartException;
import exception.OutOfStockException;
import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.mockito.internal.matchers.Or;
import repository.ComputerRepository;
import repository.ElectronicsRepository;
import repository.OrderRepository;
import repository.SmartphoneRepository;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

import static org.junit.jupiter.api.Assertions.*;

public class CartServiceIT {
    private ComputerService computerService;
    private SmartphoneService smartphoneService;
    private ElectronicsService electronicsService;
    private ProductFacade productFacade;
    private CartService cartService;
    private OrderProcessor orderProcessor;
    private OrderService orderService;
    private Computer computer;
    private Client client;


    @BeforeEach
    void setup() {
        computerService = new ComputerService(new ComputerRepository());
        smartphoneService = new SmartphoneService(new SmartphoneRepository());
        electronicsService = new ElectronicsService(new ElectronicsRepository());
        productFacade = new ProductFacade(computerService, smartphoneService, electronicsService);
        orderProcessor = new OrderProcessor(productFacade);
        orderService = new OrderService(new OrderRepository());
        computer = new Computer("B", BigDecimal.valueOf(999),
                4, Processor.AMD_RYZEN_5, Ram.GB_8, Storage.GB_512, GraphicCard.RTX_4070);
        client = new Client("A", "B", "C", "D");
        cartService = new CartService(productFacade, orderProcessor, orderService);
        productFacade.add(computer);
    }

    @Test
    void shouldAddProductToCart() {
        cartService.addToCart(Computer.class, computer.getId(), 2);

        assertEquals(1, cartService.viewCart().size());
        assertEquals(2, cartService.viewCart().get(0).getQuantity());
    }

    @Test
    void shouldThrowWhenQuantityExceedsLimit() {
        assertThrows(OutOfStockException.class,
                () -> cartService.addToCart(Computer.class, computer.getId(), 99));
        assertTrue(cartService.viewCart().isEmpty());
    }

    @Test
    void shouldCountQuantityAlreadyInCart() {
        cartService.addToCart(Computer.class, computer.getId(), 3);
        assertThrows(OutOfStockException.class, () -> cartService.addToCart(Computer.class, computer.getId(), 2));
        assertEquals(3, cartService.viewCart().get(0).getQuantity());
    }

    @Test
    void shouldAddConfiguredProduct() {
        cartService.addConfiguredToCart(computer, 2);
        assertEquals(1, cartService.viewCart().size());
    }

    @Test
    void shouldRemoveItemByPosition() {
        cartService.addToCart(Computer.class, computer.getId(), 3);
        cartService.removeFromCart(1);
        assertTrue(cartService.viewCart().isEmpty());
    }

    @Test
    void shouldThrowWhenPositionDoesNotExist() {
        assertThrows(IllegalArgumentException.class, () -> cartService.removeFromCart(1));
    }

    @Test
    void shouldRejectUnknownPromoCode() {
        assertThrows(IllegalArgumentException.class, () -> cartService.applyPromoCode("XDD"));
    }

    @Test
    void shouldLowerPriceAfterApplyingPromoCode() {
        cartService.addToCart(Computer.class, computer.getId(), 4);
        BigDecimal before = cartService.getTotalPrice();
        cartService.applyPromoCode("XMAS");

        assertTrue(cartService.getTotalPrice().compareTo(before) < 0);
    }
    @Test
    @Timeout(5)
    void shouldPlaceAndSaveOrder(){
        cartService.addToCart(Computer.class, computer.getId(), 2);
        BigDecimal totalPrice = cartService.getTotalPrice();

        Order order = cartService.placeOrder(client).join();

        assertEquals(0,totalPrice.compareTo(order.getTotalPrice()));
        assertEquals(1,order.getItems().size());
        assertTrue(cartService.viewCart().isEmpty());
        assertTrue(orderService.findAll().contains(order));
        assertEquals(2,productFacade.get(Computer.class,computer.getId()).getAvailableQuantity());
    }
    @Test
    void shouldThrowWhenPlacingEmptyOrder(){
        assertThrows(EmptyCartException.class,()->cartService.placeOrder(client));

    }
    @Test
    void shouldNotSaveOrderWhenStockWastTaken(){
        CartService other = new CartService(productFacade,orderProcessor,orderService);
        cartService.addToCart(Computer.class, computer.getId(), 4);
        other.addToCart(Computer.class, computer.getId(), 4);
        cartService.placeOrder(client).join();

        CompletableFuture<Order> orderCompletableFuture = other.placeOrder(client);

        assertThrows(CompletionException.class,orderCompletableFuture::join);
        assertEquals(1,orderService.findAll().size());
    }
}
