package racingcar;

import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;

public class GameController {
    private final Cars cars;
    private final int attemptCount;

    public GameController(Cars cars, int attemptCount) {

        if (attemptCount <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1이상이어야 합니다.");
        }

        this.cars = cars;
        this.attemptCount = attemptCount;
    }

    public void playRound() {
        for (Car car : cars.getCars()) {
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            car.move(randomNumber);
        }
    }

    public void playGame() {
        for (int i = 0; i < attemptCount; i++) {
            playRound();
        }
    }

    public List<Car> getCars() {
        return cars.getCars();
    }
}
