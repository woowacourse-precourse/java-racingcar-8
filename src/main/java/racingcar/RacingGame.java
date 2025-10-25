package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final List<Car> cars;
    private final int attemptCount;
    private int currentRound;
    private int maxMoveCount;

    public RacingGame(List<Car> cars, int attemptCount) {
        this.cars = cars;
        this.attemptCount = attemptCount;
    }

    public void playRound() {
        for (Car car : cars) {
            if (Randoms.pickNumberInRange(0, 9) >= 4) {
                car.moveForward();
            }
        }
        currentRound++;
    }

    public boolean isFinished() {
        return currentRound >= attemptCount;
    }

    private void calculateMaxMoveCount() {
        for (Car car : cars) {
            if (car.getMoveCount() > maxMoveCount) {
                maxMoveCount = car.getMoveCount();
            }
        }
    }

    private List<String> findWinnerNames() {
        List<String> winnerNames = new ArrayList<>();

        for (Car car : cars) {
            if (car.getMoveCount() == maxMoveCount) {
                winnerNames.add(car.getName());
            }
        }

        return winnerNames;
    }

    public List<Car> getCars() {
        return cars;
    }

    public List<String> getWinnerNames() {
        calculateMaxMoveCount();
        return findWinnerNames();
    }
}


