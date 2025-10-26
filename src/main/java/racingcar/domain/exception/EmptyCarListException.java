package racingcar.domain.exception;

public class EmptyCarListException extends CarException {
    public EmptyCarListException() {
        super("자동차 목록이 비어 있을 수 없습니다.");
    }
}