package racingcar.common.exception;

public enum ErrorMessage {
    CAR_NAME_NULL_OR_BLANK("자동차 이름은 비어 있을 수 없습니다."),
    CAR_NAME_TOO_LONG("자동차 이름은 5자를 초과할 수 없습니다."),
    CAR_NAME_NON_PRINTABLE("자동차 이름에 허용되지 않는 문자가 포함되어 있습니다."),
    NAME_LIST_EMPTY("유효한 자동차 이름이 하나 이상 있어야 합니다."),
    NAME_INPUT_NULL_OR_BLANK("자동차 이름 입력이 비어 있습니다."),
    ROUND_INPUT_NULL_OR_BLANK("시도 횟수 입력이 비어 있습니다."),
    ROUND_NOT_A_NUMBER("시도 횟수는 숫자여야 합니다."),
    ROUND_NOT_POSITIVE("시도 횟수는 1 이상의 정수여야 합니다."),
    ROUND_CONTAINS_SYMBOL("시도 횟수는 숫자만 포함해야 합니다."),
    PARTICIPANTS_EMPTY("참가자 목록이 비어 있습니다."),
    ROUNDS_MUST_BE_POSITIVE("라운드 수는 1 이상이어야 합니다."),
    DUPLICATE_CAR_NAME("중복된 자동차 이름이 있습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return "[ERROR] " + message;
    }
}
