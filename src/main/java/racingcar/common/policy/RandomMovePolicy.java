package racingcar.common.policy;

public class RandomMovePolicy implements MovePolicy {
    @Override
    public final boolean movable() {
        return true;
    }
}

