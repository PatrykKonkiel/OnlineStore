package service;

import exception.OrderNotFoundException;
import lombok.RequiredArgsConstructor;
import model.Order;
import repository.OrderRepository;

import java.util.List;

@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;

    public void add(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        orderRepository.save(order);
    }

    public Order get(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }
    public List<Order> findAll(){
        return orderRepository.findALl();
    }
}
