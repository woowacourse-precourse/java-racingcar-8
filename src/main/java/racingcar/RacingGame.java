package racingcar;

import racingcar.strategy.MovementStrategy;
import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final int totalRounds;
    private int currentRound;

    public RacingGame(List<String> carNames, int totalRounds, MovementStrategy movementStrategy) {
        this.cars = new Cars(carNames, movementStrategy);
        this.totalRounds = totalRounds;
        this.currentRound = 0;
    }

    public void race() {
        if (!isFinished()) {
            cars.moveAll();
            currentRound++;
        }
    }

    public boolean isFinished() {
        return currentRound >= totalRounds;
    }

    public List<String> findWinners() {
        return cars.findWinners();
    }

    public List<Integer> getCurrentPositions() {
        return cars.getCars().stream()
            .map(Car::getPosition)
            .toList();
    }

    public List<String> getCarNames() {
        return cars.getCars().stream()
            .map(Car::getName)
            .toList();
    }

    public int getCurrentRound() {
        return currentRound;
    }
}