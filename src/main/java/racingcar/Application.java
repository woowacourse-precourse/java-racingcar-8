package racingcar;

import racingcar.controller.RacingGameController;
import racingcar.model.InputHandler;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        InputHandler inputParser = new InputHandler();
        OutputView outputView = new OutputView();
        RacingGameController racingGameController = new RacingGameController(inputView, inputParser, outputView);

        racingGameController.run();
    }
}
