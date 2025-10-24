package racingcar.exception;

public class EmptyCarNameException extends IllegalArgumentException {
    private static final String MESSAGE = "자동차 이름은 비어 있을 수 없습니다.";

    public EmptyCarNameException() {
        super(MESSAGE);
    }
}
