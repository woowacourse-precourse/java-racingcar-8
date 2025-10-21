package racingcar.policy.impl;

import racingcar.policy.MovePolicy;

public class DefaultMovePolicy implements MovePolicy {

    private static final int MOVE_THRESHOLD = 4;

    @Override
    public boolean canMove(int value) {
        return value >= MOVE_THRESHOLD;
    }
}
