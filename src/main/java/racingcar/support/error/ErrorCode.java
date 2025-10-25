package racingcar.support.error;

public enum ErrorCode {
    NULL_INPUT("입력이 null 입니다."),
    EMPTY_INPUT("입력이 비어 있습니다."),
    INVALID_NAME_RULE("자동차 이름은 공백 없이 1~5자여야 합니다."),
    DUPLICATE_NAME("중복 이름이 있습니다."),
    INVALID_ATTEMPTS_FORMAT("시도 횟수는 정수여야 합니다."),
    INVALID_ATTEMPTS_RANGE("시도 횟수는 1 이상이어야 합니다.");

    private final String message;
    ErrorCode(String message) { this.message = message; }
    public String message() { return message; }
}
