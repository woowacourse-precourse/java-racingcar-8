package racingcar.strategy;

public class AlwaysStopStrategy implements MoveStrategy {
    @Override
    public boolean canMove() {
        return false; // 항상 false만 반환
    }
}
