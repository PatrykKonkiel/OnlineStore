package exception;

public class MissingComponentsException extends ShopException{
    public MissingComponentsException() {
        super("Product components cannot be null");
    }
}
