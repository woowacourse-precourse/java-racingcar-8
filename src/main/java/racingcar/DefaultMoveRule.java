package racingcar;

public class DefaultMoveRule implements MoveRule {
    private static final int THRESHOLD = 4;

    @Override
    public boolean canMove(final int number) {
        return number >= THRESHOLD;
    }
}