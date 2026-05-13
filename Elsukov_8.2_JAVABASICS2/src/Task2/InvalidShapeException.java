package Task2;

// Класс для ошибок, связанных с фигурами
public class InvalidShapeException extends Exception {

    // Конструктор с сообщением об ошибке
    public InvalidShapeException(String message) {
        super(message);
    }

    // Конструктор с сообщением и причиной
    public InvalidShapeException(String message, Throwable cause) {
        super(message, cause);
    }
}