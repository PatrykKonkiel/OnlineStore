package repository;

import model.Order;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Repository of order
 */
public class OrderRepository {
    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    /**
     * Adds order to list
     *
     * @param order order to save
     */
    public void save(Order order) {
        order.setId(nextId.getAndIncrement());
        orders.add(order);
    }

    /**
     * Find order with given id
     *
     * @param id id of order to find
     * @return order with given id
     */
    public Optional<Order> findById(Long id) {
        return orders.stream()
                .filter(order -> order.getId().equals(id)).findFirst();
    }

    /**
     * Returns all stored orders
     *
     * @return copy of order list
     */
    public List<Order> findALl() {
        return List.copyOf(orders);
    }
}
