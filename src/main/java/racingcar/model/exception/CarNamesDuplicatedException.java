package racingcar.model.exception;

public class CarNamesDuplicatedException extends IllegalArgumentException {
    public CarNamesDuplicatedException(String message) {
        super(message);
    }
}
