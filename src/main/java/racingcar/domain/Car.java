package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {

    private static final int MOVE_THRESHOLD = 4;
    private static final int MAX_NAME_LENGTH = 5;
    private static final int RANDOM_MIN_NUMBER = 0;
    private static final int RANDOM_MAX_NUMBER = 9;

    private final String name;
    private int position = 0;

    public Car(String name) {
        validateNameLength(name);
        this.name = name;
    }

    /**
     * 자동차 이름이 5자 이하인지 검증합니다.
     */
    private void validateNameLength(String name) {
        // TODO:
        // 1. name이 null이거나, name.length()가 MAX_NAME_LENGTH 보다 크면
        // 2. IllegalArgumentException 발생
    }

    /**
     * 무작위 값을 기준으로 전진 또는 정지합니다.
     */
    public void move() {
        int randomNumber = Randoms.pickNumberInRange(RANDOM_MIN_NUMBER, RANDOM_MAX_NUMBER);
        moveForward(randomNumber);
    }

    /**
     * 값이 4 이상이면 전진합니다.
     */
    private void moveForward(int number) {
        // TODO:
        // 1. number가 MOVE_THRESHOLD 이상이면 position 1 증가 (3항 연산자 X)
    }

    // --- Getter 메서드 ---

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
