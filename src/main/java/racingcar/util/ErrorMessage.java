package racingcar.util;

public enum ErrorMessage {
    // Try Count
    COUNT_IS_BLANK("시도 횟수를 입력해야 합니다."),
    COUNT_NOT_A_NUMBER("시도 횟수는 숫자여야 합니다."),
    COUNT_NOT_POSITIVE("시도 횟수는 1 이상이어야 합니다."),

    // Car Name
    NAME_IS_BLANK("자동차 이름은 공백일 수 없습니다."),
    NAME_TOO_LONG("자동차 이름은 5자 이하만 가능합니다."),

    // Car Names (List)
    NAMES_LIST_EMPTY("자동차 이름은 한 개 이상 입력되어야 합니다."),
    DUPLICATE_NAME("중복된 자동차 이름이 있습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
