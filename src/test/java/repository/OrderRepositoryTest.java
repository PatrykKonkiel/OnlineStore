package repository;

import model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
public class OrderRepositoryTest {

    private OrderRepository orderRepository;
    @Mock
    private Order order ;

    @BeforeEach
    void setup(){
        orderRepository = new OrderRepository();
    }
    @Test
    void shouldSaveOder(){
        orderRepository.save(order);
        verify(order).setId(1L);
        assertEquals(1,orderRepository.findALl().size());
    }
    @Test
    void shouldFindOrderById(){
        orderRepository.save(order);

        when(order.getId()).thenReturn(1L);

        Optional<Order> result = orderRepository.findById(1L);
        assertTrue(result.isPresent());
        assertEquals(order,result.get());
    }
    @Test
    void shouldReturnEmptyWhenIdDoesNotExist(){
        Optional<Order> result = orderRepository.findById(1L);

        assertTrue(result.isEmpty());
    }
    @Test
    void shouldReturnAllOrders(){
        Order order1 = mock(Order.class);
        orderRepository.save(order);
        orderRepository.save(order1);

        List<Order> result = orderRepository.findALl();
        assertEquals(2,result.size());
        assertTrue(result.contains(order1));
        assertTrue(result.contains(order));
    }
    @Test
    void shouldAssignDifferentIdsToOrders(){
        Order order1 = mock(Order.class);

        orderRepository.save(order);
        orderRepository.save(order1);
        verify(order).setId(1L);
        verify(order1).setId(2L);
    }

}
