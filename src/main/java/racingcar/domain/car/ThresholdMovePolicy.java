package racingcar.domain.car;


public class ThresholdMovePolicy implements MovePolicy {
    private final int THRESHOLD = 4;
    @Override
    public boolean canMove(int value) {
        return THRESHOLD <= value;
    }
}
