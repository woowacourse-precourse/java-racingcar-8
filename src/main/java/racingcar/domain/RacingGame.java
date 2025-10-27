package racingcar.domain;

import java.util.List;

public class RacingGame {

    private final Cars cars;
    private final int totalRounds;
    private int currentRound;

    public RacingGame(Cars cars, int totalRounds) {
        this.cars = cars;
        this.totalRounds = totalRounds;
        this.currentRound = 0;
    }

    public void playRound() {
        if (!isGameFinished()) {
            cars.moveAll(); // 모든 자동차 이동
            currentRound++;
        }
    }

    public boolean isGameFinished() {
        return currentRound >= totalRounds;
    }

    public List<Car> getWinners() {
        return cars.findWinners();
    }

    public List<Car> getCurrentCars() {
        return cars.getCars();
    }

    public int getCurrentRound() {
        return currentRound;
    }

    public int getTotalRounds() {
        return totalRounds;
    }
}
