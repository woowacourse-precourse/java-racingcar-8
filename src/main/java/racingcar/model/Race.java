package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class Race {
    private final Cars cars;

    public Race(Cars cars, int attemptCount) {
        validateAttemptCount(attemptCount);
        this.cars = cars;
    }

    private void validateAttemptCount(int attemptCount) {
        if (attemptCount <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    public List<Car> playRound() {
        for (Car car : cars.getCars()) {
            car.move(canMove());
        }
        return cars.getCars();
    }

    private boolean canMove() {
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }

    public List<Car> getWinners() {
        return cars.findWinners();
    }
}

