package racingcar.input;

/**
 * 입력 객체 추상화
 * 테스트 용이를 위해 도입
 */
public interface Reader {
    /**
     * 자동차 입력
     * @return 자동차 입력 값
     */
    String readCarNames();

    /**
     * 횟수 입력
     * @return 횟수 입력 값
     */
    String readRound();
}
