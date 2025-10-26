package racingcar.exception;

/**
 * '자동차 경주' 게임의 에러 메시지를 정의한다.
 */
public abstract class CarRaceError {
    public static final String LENGTH_EXCEEDING_FIVE = "경주할 자동차 이름은 5자를 초과할 수 없어요.";
    public static final String EMPTY_INPUT = "최소 하나 이상의 자동차 이름을 입력해주세요.";
    public static final String EMPTY_DELIMITER_FOR_PARSING = "경주할 자동차 이름에는 쉼표로 구분되어야 해요.";
}
