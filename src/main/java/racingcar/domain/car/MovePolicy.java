package racingcar.domain.car;

@FunctionalInterface
public interface MovePolicy {
    boolean canMove(int value);
}
