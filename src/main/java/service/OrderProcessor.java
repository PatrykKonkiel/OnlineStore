package service;

import exception.OutOfStockException;
import model.Order;
import enums.OrderStatus;
import lombok.RequiredArgsConstructor;
import model.Product;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

/**
 * Processes orders and generates invoice
 */
@RequiredArgsConstructor
public class OrderProcessor {
    private final ProductFacade productFacade;
    private final ExecutorService executor = Executors.newFixedThreadPool(4);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm z");

    /**
     * Checks stock for the ordered items, reduces available quantity of products and changes order status
     *
     * @param order order to process
     */
    public synchronized void processOrder(Order order) {
        order.getItems().forEach(cartItem -> {
            Product product = productFacade.get(cartItem.getProduct().getClass(), cartItem.getProduct().getId());
            if (product.getAvailableQuantity() < cartItem.getQuantity()) {
                throw new OutOfStockException("There is not enough stock of" + product.getName());
            }
        });
        order.getItems().forEach(cartItem -> {
            Product product = productFacade.get(cartItem.getProduct().getClass(), cartItem.getProduct().getId());
            product.setAvailableQuantity(product.getAvailableQuantity() - cartItem.getQuantity());
            productFacade.update(product, product.getId());
        });
        order.changeStatus(OrderStatus.PROCESSED);
    }

    /**
     * Process the order asynchronously
     *
     * @param order order to process
     * @return future completed with processed order
     */
    public CompletableFuture<Order> processAsyncOrder(Order order) {
        return CompletableFuture.supplyAsync(() -> {
            processOrder(order);
            return order;
        }, executor);
    }

    public void shutdown() {
        executor.shutdown();
    }

    /**
     * Generates invoice
     *
     * @param order order to invoice
     * @return formatted invoice
     */
    public String generateInvoice(Order order) {
        String items = order.getItems().stream().map(cartItem -> String.format("%s x%d (%.2f zł/unit)",
                        cartItem.getProduct().getName(),
                        cartItem.getQuantity(),
                        cartItem.getProduct().finalPrice()))
                .collect(Collectors.joining("\n"));
        return String.format("Invoice: %nDate:  %s%n" +
                        "Client: %s%n%n%s%nPrice before discount: %.2f zł%nDiscount: -%.2f zł%nTotal: %.2f zł%n",
                order.getCreatedAt().atZone(ZoneId.systemDefault()).format(DATE_FORMATTER),
                order.getClient(), items, order.getSubtotal(), order.getDiscount(), order.getTotalPrice());
    }
}
