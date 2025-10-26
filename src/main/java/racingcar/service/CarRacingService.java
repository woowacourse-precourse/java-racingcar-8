package racingcar.service;

import racingcar.dto.CarStatus;
import racingcar.model.Cars;
import racingcar.model.MoveStrategy;
import racingcar.model.Rounds;
import racingcar.model.vo.CarName;

import java.util.List;

public class CarRacingService {
    private final Cars cars;
    private final Rounds rounds;
    private final MoveStrategy moveStrategy;

    public CarRacingService(final Cars cars, final Rounds rounds, final MoveStrategy moveStrategy) {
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
        return rounds.hasNext();
    }

    public List<String> winners() {
        return cars.findWinners().stream()
                .map(CarName::value)
                .toList();
    }
}
