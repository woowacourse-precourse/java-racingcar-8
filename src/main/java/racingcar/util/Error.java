package racingcar.util;

public enum Error {

    NAME_LENGTH_INVALID("자동차 이름은 1자 이상 5자 이하만 가능합니다."),
    NAME_INPUT_EMPTY("자동차 이름이 입력되지 않았습니다."),
    TRY_COUNT_NOT_A_NUMBER("시도 횟수는 숫자로만 입력해야 합니다."),
    TRY_COUNT_NOT_POSITIVE("시도 횟수는 0보다 커야 합니다.");

    private final String message;

    Error(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void throwException() {
        throw new IllegalArgumentException(this.message);
    }
}