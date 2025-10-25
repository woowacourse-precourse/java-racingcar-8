package racingcar.model;

/**
 * 자동차의 이동 여부를 결정하는 전략 인터페이스입니다.
 */
@FunctionalInterface
public interface MoveStrategy {
    boolean isMovable();
}
