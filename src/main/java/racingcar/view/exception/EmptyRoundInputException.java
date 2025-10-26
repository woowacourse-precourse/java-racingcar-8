package racingcar.view.exception;

public class EmptyRoundInputException extends InputException {
    public EmptyRoundInputException() {
        super("시도할 회수를 입력하지 않았습니다. (입력값이 비어 있음)");
    }
}