package racingcar.global.exception;

public enum ErrorCode {
    CAR_NAME_TOO_LONG("자동차 이름 '%s'은(는) 5자 이하여야 합니다."),
    BLANK_CAR_NAME("자동차 이름으로 공백 문자는 허용하지 않습니다."),
    RACING_CAR_DUPLICATE("이름이 같은 자동차는 중복해서 경주에 참여할 수 없습니다."),
    EMPTY_RACING_CARS("경주에 참여하는 자동차가 없습니다."),
    INVALID_RANDOM_RANGE("랜덤값의 범위가 올바르지 않습니다."),
    RACING_CAR_SHORTAGE("자동차 경주 참여자는 2명 이상이어야 합니다."),
    BLANK_STRING_INPUT("입력 문자열이 빈 문자열이거나 공백입니다."),
    INVALID_TRY_COUNT("시도 횟수 '%s'은(는) 유효하지 않습니다.");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String getMessage(Object... args) {
        return String.format(message, args);
    }
}
