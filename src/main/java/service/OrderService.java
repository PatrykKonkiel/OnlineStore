package service;

import exception.OrderNotFoundException;
import lombok.RequiredArgsConstructor;
import model.Order;
import repository.OrderRepository;

import java.util.List;

/**
 * Service for saving and retrieving orders
 */
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;

    /**
     * Saves a new order
     *
     * @param order order to save
     */
    public void add(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        orderRepository.save(order);
    }

    /**
     * Retrieves order with given id
     *
     * @param id id of order
     * @return order with given id
     */
    public Order get(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    /**
     * Returns all saved orders
     *
     * @return list of all orders
     */
    public List<Order> findAll() {
        return orderRepository.findALl();
    }
}
