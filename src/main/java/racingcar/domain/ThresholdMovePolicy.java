package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class ThresholdMovePolicy implements MovePolicy {
    private final int threshold;

    public ThresholdMovePolicy(int threshold) {
        this.threshold = threshold;
    }

    @Override
    public boolean canMove() {
        return Randoms.pickNumberInRange(0,9) >= threshold;
    }
}
