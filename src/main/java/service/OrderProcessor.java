package service;

import model.Order;
import model.Product;
import enums.OrderStatus;
import lombok.RequiredArgsConstructor;

import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class OrderProcessor {
    private final ProductFacade productFacade;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    public void processOrder(Order order) {
        order.changeStatus(OrderStatus.PROCESSED);
    }

    public String generateInvoice(Order order) {
        String items = order.getItems().stream().map(cartItem -> String.format("%s x%d (%.2f zł/unit)",
                        cartItem.getProduct().getName(),
                        cartItem.getQuantity(),
                        cartItem.getProduct().getPrice()))
                .collect(Collectors.joining("\n"));
        return String.format("Invoice: %nDate:  %s%nClient: %s%n%n%s%nTotal: %.2f zł%n",
                order.getCreatedAt().format(DATE_FORMATTER), order.getClient(), items, order.getTotalPrice());
    }

}
