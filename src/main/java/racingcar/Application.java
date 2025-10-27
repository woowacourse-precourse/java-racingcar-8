package racingcar;

import racingcar.controller.CarRacingController;
import racingcar.domain.RandomNumberGenerator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        RandomNumberGenerator generator = new RandomNumberGenerator();

        CarRacingController carRacingController = new CarRacingController(inputView, outputView, generator);
        carRacingController.run();
    }
}
