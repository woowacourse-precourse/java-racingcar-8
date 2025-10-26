package racingcar.service;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.MoveStrategy;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final int roundCount;
    private final MoveStrategy moveStrategy;

    public RacingGame(Cars cars, int roundCount, MoveStrategy moveStrategy) {
        validateRoundCount(roundCount);
        this.cars = cars;
        this.roundCount = roundCount;
        this.moveStrategy = moveStrategy;
    }

    private void validateRoundCount(int roundCount) {
        if (roundCount <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    public List<List<Car>> play() {
        List<List<Car>> roundResults = new ArrayList<>();

        for (int i = 0; i < roundCount; i++) {
            cars.moveAll(moveStrategy);
            roundResults.add(new ArrayList<>(cars.getCars()));
        }

        return roundResults;
    }

    public List<Car> getWinners() {
        return cars.getWinners();
    }
}
