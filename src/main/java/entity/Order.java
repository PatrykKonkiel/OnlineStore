package entity;

import enums.OrderStatus;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

@Getter
public class Order {
    private Long id;
    private Client client;
    private List<CartItem> items;
    private BigDecimal totalPrice;
    private OrderStatus status;

    public Order(Long id, Client client, List<CartItem> items, BigDecimal totalPrice, OrderStatus status) {
        validate(client,items);
        this.id = id;
        this.client = client;
        this.items = items;
        this.totalPrice = totalPrice;
        this.status = OrderStatus.NEW;
    }

    private void validate(Client client, List<CartItem> items) {
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Item list cannot be null or empty");
        }
    }
}
