package racingcar;

import racingcar.model.Cars;
import racingcar.view.InputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();

        final String carNames = inputView.inputCarNames();
        Cars cars = new Cars(carNames);

        final long racingFrequency = inputView.inputRacingFrequency();
    }
}
