package racingcar.model;

import racingcar.dto.CarStatus;

import java.util.List;

public class CarRacing {
    private final Cars cars;
    private final Rounds rounds;
    private final MoveStrategy moveStrategy;

    public CarRacing(final Cars cars, final Rounds rounds, final MoveStrategy moveStrategy) {
        this.cars = cars;
        this.rounds = rounds;
        this.moveStrategy = moveStrategy;
    }

    public List<CarStatus> playRound() {
        cars.raceRound(moveStrategy);
        rounds.advance();
        return cars.snapshot();
    }

    public boolean canContinue() {
        return rounds.isNotFinished();
    }
}
