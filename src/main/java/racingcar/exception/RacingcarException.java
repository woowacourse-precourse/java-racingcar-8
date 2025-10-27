package racingcar.exception;

public enum RacingcarException {
    BLANK_INPUT("입력값이 공백입니다."),
    NOT_INTEGER_INPUT("입력값이 정수여야 합니다."),

    NOT_POSITIVE_NUMBER("입력 값이 음수이거나 0입니다."),
    INVALID_ROUND_VALUE("라운드 값은 양의 정수여야 합니다."),

    BLANK_CAR_NAME("차 이름이 존재하지 않습니다."),
    EMPTY_CAR_NAMES("차 이름이 존재하지 않습니다."),
    TOO_LONG_CAR_NAME("레이싱카 이름은 5글자 보다 길 수 없습니다."),

    NO_PARTICIPATING_CAR("레이싱에 참여하는 자동차는 1대 이상이여야 합니다."),
    EMPTY_WINNER_CAR("우승자는 한 명 이상이어야합니다."),

    EMPTY_RECORD("입력된 레코드가 없습니다");

    private final String message;

    RacingcarException(String message) {
        this.message = message;
    }

    public String getMessage() {
        return this.message;
    }
}
