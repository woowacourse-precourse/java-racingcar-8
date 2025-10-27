package racingcar.support;

public final class ErrorMessage {

    private ErrorMessage() {
    }

    // 자동차 이름 관련 message
    public static final String CAR_NAME_MINIMUM_COUNT =
            "자동차는 최소 2대 이상이어야 합니다.";

    public static final String CAR_NAME_EMPTY =
            "자동차 이름은 비어 있을 수 없습니다.";

    public static final String CAR_NAME_ONLY_WHITESPACE =
            "자동차 이름은 공백만으로 구성될 수 없습니다.";

    public static final String CAR_NAME_TOO_LONG =
            "자동차 이름은 1자 이상 5자 이하만 가능합니다.";

    public static final String CAR_NAME_DUPLICATED =
            "중복된 자동차 이름은 허용되지 않습니다.";

    // 시도 횟수 관련 message
    public static final String ATTEMPT_NOT_A_NUMBER =
            "시도 횟수는 숫자여야 합니다.";

    public static final String ATTEMPT_NOT_POSITIVE =
            "시도 횟수는 1 이상의 정수여야 합니다.";
}
