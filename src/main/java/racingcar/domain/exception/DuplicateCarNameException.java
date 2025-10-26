package racingcar.domain.exception;

public class DuplicateCarNameException extends CarException {
    public DuplicateCarNameException(String name) {
        super("자동차 이름이 중복될 수 없습니다. (중복된 이름: " + name + ")");
    }
}