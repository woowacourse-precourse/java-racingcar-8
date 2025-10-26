package racingcar.domain.exception;

public abstract class CarException extends IllegalArgumentException {
    protected CarException(String message) {
        super(message);
    }
}