package racingcar.exception;

public enum ErrorMessage {
    DUPLICATE_CAR_NAME("중복된 자동차 이름이 존재합니다."),
    INVALID_CAR_NAME_LENGTH("자동차 이름은 1~5자여야 합니다."),
    INVALID_ATTEMPT_COUNT("시도 횟수는 1 이상의 숫자를 입력해주세요."),
    ;

    private static final String PREFIX = "[ERROR] ";

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return String.format("%s%s", PREFIX, message);
    }
}
