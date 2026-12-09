package exception;

import storage.Product;

public class ProductException extends Exception {
    public ProductException() { super("Ошибка!");}
    public ProductException(String message) {super(message);}
}