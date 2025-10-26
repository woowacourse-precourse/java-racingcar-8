package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class RacingGame {
    private static final int MIN_RANDOM_VALUE = 0;
    private static final int MAX_RANDOM_VALUE = 9;

    private final Cars cars;

    public RacingGame(Cars cars) {
        this.cars = cars;
    }

    public void play(int attemptCount) {
        for (int i = 0; i < attemptCount; i++) {
            playRound();
        }
    }

    public void playRound() {
        for (Car car : cars.getCars()) {
            int randomValue = generateRandomValue();
            car.move(randomValue);
        }
    }

    private int generateRandomValue() {
        return Randoms.pickNumberInRange(MIN_RANDOM_VALUE, MAX_RANDOM_VALUE);
    }

    public Cars getCars() {
        return cars;
    }
}

