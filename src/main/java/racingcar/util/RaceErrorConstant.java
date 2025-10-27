package racingcar.util;

/**
 * 경주 관련 에러 메시지를 정의하는 클래스.
 */
public class RaceErrorConstant {
    public static final String INVALID_CAR_INPUT = "차량 이름은 최소 한 개 이상 입력되어야 합니다.";
    public static final String INVALID_CAR_NAME_LENGTH = "각 차량 이름은 1자 이상 5자 이하이어야 합니다.";
    public static final String INVALID_CAR_NAME_FORMAT = "차량 이름은 특수문자를 포함할 수 없습니다.";
    public static final String INVALID_RACE_COUNT = "시도 횟수는 1회 이상이어야 합니다.";
    public static final String INVALID_RACE_COUNT_FORMAT = "시도 횟수는 숫자여야 합니다.";
}
