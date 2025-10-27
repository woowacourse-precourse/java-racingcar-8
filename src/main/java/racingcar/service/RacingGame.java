package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.view.OutputView;

public class RacingGame {

    private final Cars cars;
    private final int randomNumberStart = 0;
    private final int randomNumberEnd = 9;

    public RacingGame(Cars cars) {
        this.cars = cars;
    }

    public void playRound() {
        for (Car car : cars.getCars()) {
            int randomNumber = Randoms.pickNumberInRange(randomNumberStart,randomNumberEnd);
            if (randomNumber >= 4) {
                car.move();
            }
        }
    }

}
