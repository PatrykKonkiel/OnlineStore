package exception;

public class EmptyProductListException extends ShopException {
    public EmptyProductListException() {
        super("There is no products");
    }
}
