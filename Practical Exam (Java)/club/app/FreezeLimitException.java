package club.app;

public class FreezeLimitException extends IllegalArgumentException {
    public FreezeLimitException(String message) {
        super(message);
    }
}
