package racingcar.constant;

public enum ErrorMessage {
    INVALID_INPUT("입력이 null, 빈 문자열이거나 공백으로만 이루어질 수 없습니다."),

    INVALID_CAR_NAME_EMPTY("자동차 이름은 비어 있을 수 없습니다."),
    INVALID_CAR_NAME_TOO_LONG("자동차 이름은 5자를 초과할 수 없습니다."),

    INVALID_CAR_NAME_DUPLICATE("중복된 자동차 이름이 존재합니다."),

    INVALID_ROUND_COUNT_FORMAT("시도 횟수는 숫자만 입력할 수 있습니다."),
    INVALID_ROUND_COUNT_RANGE("시도 횟수는 1 이상의 숫자여야 합니다.");


    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
