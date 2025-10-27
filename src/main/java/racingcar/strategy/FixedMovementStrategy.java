package racingcar.strategy;

public class FixedMovementStrategy implements MovementStrategy {
    private final boolean moveResult;

    public FixedMovementStrategy(boolean moveResult) {
        this.moveResult = moveResult;
    }

      @Override
    public boolean shouldMove() {
        return moveResult;
    }
}