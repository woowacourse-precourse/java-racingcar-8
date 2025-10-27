package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class MovingStrategy {
    private static final int MIN_RANDOM_VALUE = 0;
    private static final int MAX_RANDOM_VALUE = 9;
    private static final int MOVING_THRESHOLD = 4;

    public boolean shouldMove() {
        int randomValue = generateRandomValue();
        return isMovingValue(randomValue);
    }

    private int generateRandomValue() {
        return Randoms.pickNumberInRange(MIN_RANDOM_VALUE, MAX_RANDOM_VALUE);
    }

    private boolean isMovingValue(int value) {
        return value >= MOVING_THRESHOLD;
    }
}
