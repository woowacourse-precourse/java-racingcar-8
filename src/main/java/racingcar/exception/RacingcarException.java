package racingcar.exception;

/**
 * 레이싱카 애플리케이션 전반에서 사용하는 에러 메시지를 정의한다.
 */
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

    /**
     * 예외 메시지를 반환한다.
     *
     * @return 사용자에게 노출할 예외 메시지
     */
    public String getMessage() {
        return this.message;
    }
}
