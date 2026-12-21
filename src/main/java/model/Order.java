package model;

import enums.OrderStatus;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Getter
public class Order {
    private Long id;
    private Client client;
    private List<CartItem> items;
    private BigDecimal totalPrice;
    private OrderStatus status;
    private Instant createdAt;

    public Order(Long id, Client client, List<CartItem> items, BigDecimal totalPrice) {
        validate(client, items);
        this.id = id;
        this.client = client;
        this.items = items;
        this.totalPrice = totalPrice;
        this.status = OrderStatus.NEW;
        this.createdAt = Instant.now();
    }

    private void validate(Client client, List<CartItem> items) {
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Item list cannot be null or empty");
        }
    }

    public BigDecimal getSubtotal() {
        return items.stream().map(CartItem::totalPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal getDiscount() {
        return getSubtotal().subtract(totalPrice);
    }

    public void changeStatus(OrderStatus status) {
        this.status = status;
    }
}
