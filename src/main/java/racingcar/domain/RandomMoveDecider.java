package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveDecider implements MoveDecider {
    private final int min;
    private final int max;
    private final int threshold;

    public RandomMoveDecider(int min, int max, int threshold) {
        this.min = min;
        this.max = max;
        this.threshold = threshold;
    }

    @Override
    public boolean canMove() {
        int value = Randoms.pickNumberInRange(min, max);
        return value >= threshold;
    }
}
