package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class RacingGame {

    private static final int MIN_RANDOM_NUMBER = 0;
    private static final int MAX_RANDOM_NUMBER = 9;
    private static final int MOVE_THRESHOLD = 4;

    private final Cars cars;

    public RacingGame(Cars cars) {
        this.cars = cars;
    }

    public void playRound() {
        for (int i = 0; i < cars.getCars().size(); i++) {
            int randomNumber = generateRandomNumber();
            if (isRandomNumberAboveMoveThreshold(randomNumber)) {
                cars.moveForwardCar(i);
            }
        }
    }

    private int generateRandomNumber() {
        return Randoms.pickNumberInRange(MIN_RANDOM_NUMBER, MAX_RANDOM_NUMBER);
    }

    private boolean isRandomNumberAboveMoveThreshold(int randomNumber) {
        return randomNumber >= MOVE_THRESHOLD;
    }

    public Cars getCars() {
        return cars;
    }
}