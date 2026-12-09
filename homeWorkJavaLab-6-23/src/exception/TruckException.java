package exception;

public class TruckException extends Exception {
    public TruckException() {
        super("ошибка!");
    }
    public TruckException(String message) {
        super(message);
    }
}