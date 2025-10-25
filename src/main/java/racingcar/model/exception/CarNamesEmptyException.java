package racingcar.model.exception;

public class CarNamesEmptyException extends IllegalArgumentException {
    public CarNamesEmptyException(String message) {
        super(message);
    }
}
