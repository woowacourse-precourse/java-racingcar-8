package racingcar.domain.race.strategy;

public interface MoveStrategy<T> {
    int decideMovement(T input);
}

