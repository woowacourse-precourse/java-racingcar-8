package racingcar.domain.exception;

public class EmptyCarNameException extends CarException {
    public EmptyCarNameException() {
        super("자동차 이름은 비어 있을 수 없습니다.");
    }
}