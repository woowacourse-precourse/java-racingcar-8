package racingcar.exception;

public class EmptyCarNameException extends IllegalArgumentException {
    public EmptyCarNameException(String message) {
        super(message);
    }
}
