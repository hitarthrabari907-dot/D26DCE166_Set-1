package club.app;

public class InvalidDurationException extends IllegalArgumentException {
    public InvalidDurationException(String message) {
        super(message);
    }
}
