package racingcar.domain;

public class StubMoveStrategy implements MoveStrategy {
    private final boolean movable;

    public StubMoveStrategy(boolean movable) {
        this.movable = movable;
    }

    @Override
    public boolean isMovable() {
        return movable;
    }
}
