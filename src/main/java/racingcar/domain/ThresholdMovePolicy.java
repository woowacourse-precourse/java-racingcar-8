package racingcar.domain;

public class ThresholdMovePolicy implements MovePolicy {

    @Override
    public boolean canMove(int randomValue) {
        return false;
    }
}
