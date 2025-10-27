package racingcar.domain;

@FunctionalInterface
public interface MoveDecider {
    boolean canMove();
}
