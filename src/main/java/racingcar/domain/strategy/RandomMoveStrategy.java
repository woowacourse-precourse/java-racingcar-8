package racingcar.domain.strategy;

public final class RandomMoveStrategy implements MoveStrategy {

    @Override
    public boolean movable() {
        return false;
    }
}
