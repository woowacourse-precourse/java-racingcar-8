package racingcar.controller;

import racingcar.model.InputValidator;
import racingcar.view.InputView;

public class RacingController {
    InputView inputView = new InputView();
    InputValidator inputValidator = new InputValidator();

    public void run() {
        try {
            String carNames = inputView.readCarName();
            inputValidator.validateCarNames(carNames);
        } catch(Exception e) {
            throw new IllegalArgumentException(e.getMessage(), e);
        }
    }
}
