package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Car;
import racingcar.domain.Cars;

public class GameManager {
    private final Cars cars;
    private int rounds;

    public GameManager(Cars cars, int rounds) {
        this.cars = cars;
        this.rounds = rounds;
    }

    public void playRound() {
        rounds--;
        for (Car car : cars.asList()) {
            int rollResult = Randoms.pickNumberInRange(0, 9);
            car.moveByRoll(rollResult);
        }
    }

    public int getRounds() {
        return rounds;
    }

    public Cars getCurrentCars() {
        return cars;
    }

    public Cars getWinnerCars() {
        int bestScore = cars.getBestScore();

        return cars.findCarsByScore(bestScore);
    }

    public boolean hasMoreRounds() {
        return rounds > 0;
    }
}
