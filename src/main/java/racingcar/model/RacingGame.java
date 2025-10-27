package racingcar.model;

import racingcar.model.rule.MoveRule;

public class RacingGame {

    private final Cars cars;
    private final TrialCount trialCount;
    private final MoveRule moveRule;

    public RacingGame(Cars cars, TrialCount trialCount, MoveRule moveRule) {
        this.cars = cars;
        this.trialCount = trialCount;
        this.moveRule = moveRule;
    }

    public RaceHistory start() {
        RaceHistory raceHistory = new RaceHistory();

        for (int i = 0; i < trialCount.getValue(); i++) {
            cars.moveAll(moveRule);
            raceHistory.add(cars);
        }

        return raceHistory;
    }

    public Cars getWinners() {
        int maxPosition = findMaxPosition(cars);
        return findMaxPositionCars(cars, maxPosition);
    }

    private int findMaxPosition(Cars cars) {
        return cars.getCars()
                .stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    private Cars findMaxPositionCars(Cars cars, int maxPosition) {
        return Cars.fromCars(cars.getCars()
                .stream()
                .filter(car -> car.getPosition() == maxPosition)
                .toList());
    }
}
