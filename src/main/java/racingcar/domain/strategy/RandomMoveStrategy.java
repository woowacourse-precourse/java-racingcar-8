package racingcar.domain.strategy;

public enum RandomMoveStrategy implements MoveStrategy {
    INSTANCE;

    @Override
    public boolean movable(int number) {
        return number >= 4;
    }
}
