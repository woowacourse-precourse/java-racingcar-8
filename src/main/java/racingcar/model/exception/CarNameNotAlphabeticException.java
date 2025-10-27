package racingcar.model.exception;

public class CarNameNotAlphabeticException extends IllegalArgumentException {
    public CarNameNotAlphabeticException(String message) {
        super(message);
    }
}
