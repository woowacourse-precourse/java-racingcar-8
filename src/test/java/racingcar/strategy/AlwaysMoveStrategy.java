package racingcar.strategy;

public class AlwaysMoveStrategy implements MoveStrategy {
    @Override
    public boolean canMove() {
        return true; // 무조건 true만 반환
    }
}
