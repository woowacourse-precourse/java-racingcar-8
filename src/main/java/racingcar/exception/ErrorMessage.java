package racingcar.exception;

public enum ErrorMessage {
    EMPTY_INPUT("입력값이 없습니다. "),
    INVALID_COUNT_RANGE("시도 횟수는 1회 이상이어야 합니다. "),
    INVALID_COUNT_FORMAT("시도 횟수는 숫자로 입력해주세요. "),
    INVALID_CAR_NAME_RANGE("자동차 이름은 5자 이하여야 합니다. "),
    NOT_EMPTY_CAR_NAME("자동차 이름은 공백일 수 없습니다"),
    DUPLICATE_CAR_NAME("중복된 자동차 이름이 있습니다. "),
    MINIMUM_CAR_COUNT_REQUIRED("자동차는 1대 이하일 수 없습니다. ");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage(String value) {
        return message + value;
    }

    public String getMessage() {
        return message;
    }
}
