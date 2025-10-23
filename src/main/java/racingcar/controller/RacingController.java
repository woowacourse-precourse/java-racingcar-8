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
        Cars cars = new Cars(carNames);

        final long racingFrequency = inputView.inputRacingFrequency();
    }
}
