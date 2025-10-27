package racingcar.model;

import java.util.ArrayList;
import java.util.List;
import racingcar.model.rule.MoveRule;

public class RacingGame {

    private final List<Car> cars;
    private final TrialCount trialCount;
    private final MoveRule moveRule;

    public RacingGame(List<Car> cars, TrialCount trialCount, MoveRule moveRule) {
        this.cars = cars;
        this.trialCount = trialCount;
        this.moveRule = moveRule;
    }

    public RaceHistory start() {
        RaceHistory raceHistory = new RaceHistory();

        for (int i = 0; i < trialCount.getValue(); i++) {
            cars.forEach(car -> car.tryMove(moveRule));
            raceHistory.add(new ArrayList<>(cars));
        }

        return raceHistory;
    }
}
