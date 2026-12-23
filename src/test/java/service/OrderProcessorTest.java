package service;

import enums.*;
import exception.OutOfStockException;
import model.CartItem;
import model.Client;
import model.Computer;
import model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.lenient;

@ExtendWith(MockitoExtension.class)
public class OrderProcessorTest {
    @Mock
    private ProductFacade productFacade;
    private OrderProcessor orderProcessor;
    private Computer computer;

    @BeforeEach
    void setup(){
        orderProcessor = new OrderProcessor(productFacade);
        computer = new Computer("A", BigDecimal.valueOf(1000), 5,
                Processor.AMD_RYZEN_5, Ram.GB_32, Storage.GB_512, GraphicCard.RTX_4070);
        computer.setId(1L);
        lenient().when(productFacade.get(Computer.class,1L)).thenReturn(computer);
    }
    private Order order(int quantity){
        return new Order(new Client("A","B","C","D"), List.of(new CartItem(computer,quantity)),BigDecimal.valueOf(1000));
    }
    @Test
    void shouldReduceStockAndChangeStatus(){
        Order order= order(3);

        orderProcessor.processOrder(order);

        assertEquals(2,computer.getAvailableQuantity());
        assertEquals(OrderStatus.PROCESSED,order.getStatus());
    }
    @Test
    void shouldThrownWhenNotEnoughStock(){
        Order order = order(6);

        assertThrows(OutOfStockException.class,()->orderProcessor.processOrder(order));
    }

    @Test
    void shouldProcessOrderAsynchronously(){
        Order order = order(1);

        Order result = orderProcessor.processAsyncOrder(order).join();

        assertSame(order,result);
        assertEquals(4,computer.getAvailableQuantity());
    }
    @Test
    void shouldCompleteExceptionallyWhenNotEnoughStock(){
        CompletableFuture<Order> orderCompletableFuture = orderProcessor.processAsyncOrder(order(6));

        assertThrows(CompletionException.class,orderCompletableFuture::join);
    }

}
