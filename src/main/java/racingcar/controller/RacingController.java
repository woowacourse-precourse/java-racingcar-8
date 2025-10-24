package racingcar.controller;

import racingcar.model.Cars;
import racingcar.view.InputView;

public class RacingController {

    private final InputView inputView;

    public RacingController(final InputView inputView) {
        this.inputView = inputView;
    }

    public void startRacing() {
        final String carNames = inputView.inputCarNames();
        final Cars cars = new Cars(carNames);

        final long racingFrequency = inputView.inputRacingFrequency();

        moveRandomCars(cars, racingFrequency);
    }

    private void moveRandomCars(final Cars cars, final long racingFrequency) {
        for (int i = 0; i < racingFrequency; i++){
            cars.move();
        }
    }
}
