package racingcar.domain;

import racingcar.strategy.MoveStrategy;

import java.util.List;

public final class RacingGame {
    public RacingGame(List<Car> cars) {

    }

    public void playOneRound(List<MoveStrategy> strategies) {
        throw new UnsupportedOperationException("TBD");
    }

    public void playOneRound(MoveStrategy strategy) {
        throw new UnsupportedOperationException("TBD");
    }

    public Winners findWinners() {
        throw new UnsupportedOperationException("TBD");
    }

    public List<Car> cars() {
        throw new UnsupportedOperationException("TBD");
    }
}
