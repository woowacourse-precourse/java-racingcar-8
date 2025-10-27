package racingcar;

public class DefaultMovementRule implements MovementRule {

    private static final int MOVE_THRESHOLD = 4;

    @Override
    public boolean canMove(int number) {
        return number >= MOVE_THRESHOLD;
    }
}
