package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.domain.CarsFactory;
import racingcar.view.InputView;


public class RacingCarController {
    public void run() {
        Cars cars = createCars();
    }

    private Cars createCars() {
        return CarsFactory.createCars(InputView.inputCarNames());
    }
}
