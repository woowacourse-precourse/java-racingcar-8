package racingcar.domain.exception;

public class CarNameLengthExceededException extends CarException {
    public CarNameLengthExceededException(String name) {
        super("자동차 이름은 5자 이하만 가능합니다. (입력값: " + name + ")");
    }
}