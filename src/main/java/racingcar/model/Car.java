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
     * threshold보다 큰 경우 전진이 가능함을 반환하는 함수
     * @param randomNumber
     * @return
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
