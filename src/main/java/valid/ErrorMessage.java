package valid;

public enum ErrorMessage {

    INVALID_CAR_NAME("자동차 이름이 올바르지 않습니다."),
    EMPTY_CAR_NAME("자동차 이름은 공백일 수 없습니다."),
    CAR_NAME_TOO_LONG("자동차 이름은 5자 이하여야 합니다."),
    EMPTY_INPUT("입력값이 비어있습니다."),
    INVALID_TRY_COUNT("시도 횟수는 양의 정수만 가능합니다."),
    NON_POSITIVE_TRY_COUNT("시도 횟수는 1 이상이어야 합니다."),
    NULL_INPUT("입력값이 존재하지 않습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }

    public IllegalArgumentException exception() {
        return new IllegalArgumentException(message);
    }
}
