package racingcar.domain.racing.strategy;

public interface MoveStrategy<T> {
    int decideMovement(T input);
}

