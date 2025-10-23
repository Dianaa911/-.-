// Кастомная непроверяемая ошибка
public class RoomAlreadyBookedException extends RuntimeException {
    public RoomAlreadyBookedException(String message) {
        super(message);
    }

    public RoomAlreadyBookedException(String message, Throwable cause) {
        super(message, cause);
    }
}