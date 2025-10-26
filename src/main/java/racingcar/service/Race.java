package racingcar.service;

import java.util.ArrayList;
import java.util.List;
import racingcar.controller.dto.CarState;
import racingcar.controller.dto.RaceResult;
import racingcar.controller.dto.RoundSnapshot;
import racingcar.domain.entity.Car;
import racingcar.domain.entity.Cars;
import racingcar.domain.vo.AttemptCount;
import racingcar.policy.MoveStrategy;

public class Race {
    private final Cars cars;
    private final MoveStrategy moveStrategy;

    public Race(Cars cars, MoveStrategy moveStrategy) {
        this.cars = cars;
        this.moveStrategy = moveStrategy;
    }

    public RaceResult play(AttemptCount attemptCount) {
        List<RoundSnapshot> roundSnapshots = new ArrayList<>();
        for (int i = 0; i < attemptCount.getValue(); i++) {
            cars.moveAll(moveStrategy);
            List<CarState> carStates = new ArrayList<>();
            for (Car car : cars.getValues()) {
                carStates.add(new CarState(
                        car.getName().getValue(),
                        car.getPosition().getValue()
                ));
            }
            roundSnapshots.add(new RoundSnapshot(carStates));
        }

        Referee referee = new Referee();
        List<String> winners = referee.findWinners(cars);

        return new RaceResult(roundSnapshots, winners);
    }
}
