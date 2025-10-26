package racingcar.exception;

public final class ErrorMessage {
    public static final String CAR_NAME_NOT_NULL = "자동차 이름은 null일 수 없습니다.";
    public static final String CAR_NANE_LENGTH_INVALID = "자동차 이름은 1자 이상 5자 이하만 가능합니다.";
    public static final String CAR_LESS_THAN_ONE = "자동차는 최소 한 대 이상이어야 합니다.";
    public static final String ATTEMPTS_NOT_NUMBER = "시도 횟수는 숫자여야 합니다.";
    public static final String ATTEMPTS_LESS_THAN_ZERO = "시도 횟수는 0 이상의 숫자여야 합니다.";
    public static final String POSITION_LESS_THAN_ZERO = "위치는 0 이상이어야 합니다.";

    private ErrorMessage() {
    }
}
