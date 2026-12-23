package exception;

public class OrderNotFoundException extends ShopException {
    public OrderNotFoundException(Long id) {
        super("Order with this id " + id + "does not exist");
    }
}
