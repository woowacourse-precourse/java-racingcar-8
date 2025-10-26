package racingcar.view.exception;

public abstract class InputException extends IllegalArgumentException {
    protected InputException(String message) {
        super(message);
    }
}