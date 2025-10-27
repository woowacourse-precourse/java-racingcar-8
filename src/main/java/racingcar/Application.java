package racingcar;

import racingcar.controller.CarRacingGameController;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        CarRacingGameController controller = new CarRacingGameController(new InputView(), new OutputView());
        controller.run();
    }
}
