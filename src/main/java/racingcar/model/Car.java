package racingcar.model;

import racingcar.utils.NumberGenerator;
import racingcar.utils.RacingNumberGenerator;

/**
 * 자동차 클래스
 */
public class Car {
    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;
    private static final int MOVE_THRESHOLD = 4;
    private final String name;
    private int position;
    private final NumberGenerator numberGenerator;

    public Car(String name) {
        this.name = name;
        this.position = 0;
        this.numberGenerator = new RacingNumberGenerator();
    }

    public Car(String name, NumberGenerator numberGenerator) {
        this.name = name;
        this.position = 0;
        this.numberGenerator = numberGenerator;
    }

    /**
     * 자동차의 position을 전진 or 정지하는 함수
     */
    public void move() {
        int randomNumber = numberGenerator.generate();
        if (canMove(randomNumber)) {
            position++;
        }
    }

    /**
     * 주어진 난수가 이동 임계값(threshold) 이상인지 판단하여
     * 자동차가 전진할 수 있는지를 반환한다.
     *
     * @param randomNumber 이동 가능 여부를 판단할 난수 값
     * @return {@code true} - randomNumber가 MOVE_THRESHOLD 이상인 경우(전진 가능)<br>
     *         {@code false} - MOVE_THRESHOLD 미만인 경우(전진 불가능)
     */
    private boolean canMove(int randomNumber) {
        return randomNumber >= MOVE_THRESHOLD;
    }

    public int getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }
}
