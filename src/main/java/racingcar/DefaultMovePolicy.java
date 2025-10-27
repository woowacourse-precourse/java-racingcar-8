package racingcar;

public final class DefaultMovePolicy implements MovePolicy {
    private static final int THRESHOLD = 4;

    @Override
    public boolean canMove(final int number) {
        return number >= THRESHOLD;
    }
}
