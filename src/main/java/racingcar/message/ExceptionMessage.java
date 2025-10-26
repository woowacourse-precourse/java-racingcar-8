package racingcar.message;

public enum ExceptionMessage {
    EMPTY_INPUT("입력값이 비어있습니다."),
    INVALID_NAME_LENGTH("자동차 이름은 5자 이하여야 합니다."),
    INVALID_CHARACTER("자동차 이름은 영어와 숫자만 포함할 수 있습니다."),
    INSUFFICIENT_CAR_COUNT("자동차는 2대 이상이어야 합니다."),
    NOT_NUMERIC_INPUT("시도할 횟수 입력은 숫자만 가능합니다"),
    NOT_POSITIVE("시도할 횟수는 0보다 큰 숫자여야 합니다."),
    INTEGER_OVERFLOW("입력값이 정수의 최댓값을 초과했습니다.");

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
