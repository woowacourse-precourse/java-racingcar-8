package racingcar;

import racingcar.controller.RacingController;
import racingcar.model.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        RacingController controller = new RacingController(new InputView(), new OutputView(), new RacingGame());
        controller.run();
    }
}
