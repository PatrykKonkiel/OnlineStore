package service;

import exception.OrderNotFoundException;
import model.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import repository.OrderRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {
    @Mock
    private OrderRepository orderRepository;
    @Mock
    private Order order;
    @InjectMocks
    private OrderService orderService;

    @Test
    void shouldSaveOrder() {
        orderService.add(order);

        verify(orderRepository).save(order);
    }

    @Test
    void shouldThrownOrderIsNull() {
        assertThrows(IllegalArgumentException.class, () -> orderService.add(null));
    }

    @Test
    void shouldReturnOrderById() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        assertSame(order, orderService.get(1L));
    }

    @Test
    void shouldThrowWhenOrderNotFound() {
        when(orderRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(OrderNotFoundException.class, () -> orderService.get(1L));
    }

    @Test
    void shouldReturnAllOrders() {
        when(orderRepository.findALl()).thenReturn(List.of(order));
        assertEquals(List.of(order), orderService.findAll());
    }
}
