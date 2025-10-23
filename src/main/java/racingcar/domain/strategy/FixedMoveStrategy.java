package racingcar.domain.strategy;

public class FixedMoveStrategy implements MoveStrategy {
    private final boolean shouldMove;

    public FixedMoveStrategy(boolean shouldMove) {
        this.shouldMove = shouldMove;
    }

    @Override
    public boolean shouldMove() {
        return shouldMove;
    }
}
