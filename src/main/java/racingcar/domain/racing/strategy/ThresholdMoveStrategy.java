package racingcar.domain.racing.strategy;

public class ThresholdMoveStrategy implements MoveStrategy<Integer> {
    private static final int THRESHOLD = 4;
    private static final int MOVE_DISTANCE = 1;
    private static final int STOP_DISTANCE = 0;

    @Override
    public int decideMovement(Integer input) {
        return input >= THRESHOLD ? MOVE_DISTANCE : STOP_DISTANCE;
    }
}
