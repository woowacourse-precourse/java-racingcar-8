package racingcar.exception;

public class NotNumericInputException extends IllegalArgumentException {
    private static final String MESSAGE = "숫자만 입력하세요.";

    public NotNumericInputException() {
        super(MESSAGE);
    }
}
