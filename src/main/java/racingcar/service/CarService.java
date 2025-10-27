package racingcar.service;

import racingcar.view.OutputView;
import racingcar.domain.RandomNumbers;
import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;

public class CarService {

    RandomNumbers randomNumbers = new RandomNumbers();
    OutputView outputView = new OutputView();

    public void moveCars(Cars cars) {
        for (Car car : cars.getCars()) {
            car.moveIfPossible(randomNumbers
                    .getRandomNumber());
        }
    }

    public void runRace(int AttemptCount, Cars cars) {
        for (int i = 0; i < AttemptCount; i++) {
            moveCars(cars);
            outputView.currentStatusMessage(cars);
        }
    }

    public List<Car> determineWinner(Cars cars) {
        return cars.findWinners();
    }
}
