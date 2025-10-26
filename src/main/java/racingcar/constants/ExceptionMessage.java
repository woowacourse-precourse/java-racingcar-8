package racingcar.constants;

public enum ExceptionMessage {
    // RacingCarName
    CAR_NAME_CANNOT_BE_EMPTY("자동차 이름은 공백이 될 수 없습니다"),
    INVALID_CAR_NAME_FORMAT("이름은 한글, 영어, 숫자, 공백만 포함 가능합니다.(특수 문자, 자음, 모음 불가)"),
    INVALID_CAR_NAME_LENGTH("자동차 이름은 %d자 이상, %d자 이하여야 합니다."),

    // RacingCarManager
    INVALID_CAR_RANGE("자동차 개수는 %d대 이상, %d대 이하여야 합니다."),
    CAR_NAME_CANNOT_BE_DUPLICATE("자동차 이름은 중복될 수 없습니다."),

    // RacingCar
    CAR_DISTANCE_CANNOT_BE_NEGATIVE("거리는 0 이상이어야 합니다."),

    // RacingCarGame
    INVALID_ROUND_RANGE("반복은 %d회 이상, %d회 이하여야 합니다."),

    // I/O
    INVALID_ROUND_COUNT_FORMAT("반복 횟수는 숫자만 입력해야 합니다.");


    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String getMessage(Object... args) {
        return String.format(message, args);
    }
}