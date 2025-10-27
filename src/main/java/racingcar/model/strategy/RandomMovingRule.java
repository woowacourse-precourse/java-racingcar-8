package racingcar.model.strategy;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMovingRule implements MovingRule {
    private static final int MOVABLE_NUMBER = 4;
    private static final int RANDOM_MAX_NUMBER = 9;
    private static final int RANDOM_MIN_VALUE = 0;

    private RandomMovingRule() {
    }

    public static RandomMovingRule create() {
        return new RandomMovingRule();
    }

    @Override
    public boolean movable() {
        int randomNumber = getRandomNumber();
        return MOVABLE_NUMBER <= randomNumber;
    }

    private int getRandomNumber() {
        return Randoms.pickNumberInRange(RANDOM_MIN_VALUE, RANDOM_MAX_NUMBER);
    }
}
