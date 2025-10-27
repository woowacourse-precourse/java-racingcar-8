package racingcar.domain;

public class ThresholdMovePolicy implements MovePolicy {

    private static final int THRESHOLD = 4;

    @Override
    public boolean canMove(final int randomValue) {
        return randomValue >= THRESHOLD;
    }
}
