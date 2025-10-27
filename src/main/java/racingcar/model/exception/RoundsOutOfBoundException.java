package racingcar.model.exception;

public class RoundsOutOfBoundException extends IllegalArgumentException {
    public RoundsOutOfBoundException(String message) {
        super(message);
    }
}
