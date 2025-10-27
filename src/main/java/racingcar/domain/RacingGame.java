package racingcar.domain;

import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final int roundCount;

    public RacingGame(Cars cars, int roundCount) {
        this.cars = cars;
        this.roundCount = roundCount;
    }

    public void playRound() {
        cars.moveAll();
    }

    public int getRoundCount() {
        return roundCount;
    }

    public List<Car> getCurrentState() {
        return cars.getCars();
    }

    public List<String> getWinners() {
        return cars.getWinnerNames();
    }
}
