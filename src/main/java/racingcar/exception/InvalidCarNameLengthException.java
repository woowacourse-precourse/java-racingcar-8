package racingcar.exception;

public class InvalidCarNameLengthException extends IllegalArgumentException {
    private static final String MESSAGE = "차 이름은 5자 이하여야 합니다.";

    public InvalidCarNameLengthException() {
        super(MESSAGE);
    }
}
