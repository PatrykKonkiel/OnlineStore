package exception;

public class OutOfStockException extends ShopException {
    public OutOfStockException(String productName) {
        super("Not enough stock for " + productName);
    }
}
