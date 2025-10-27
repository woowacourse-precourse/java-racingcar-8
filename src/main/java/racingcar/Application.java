package racingcar;

import racingcar.controller.RacingGameController;
import racingcar.util.InputParser;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        InputParser inputParser = new InputParser();
        OutputView outputView = new OutputView();
        RacingGameController racingGameController = new RacingGameController(inputView, inputParser, outputView);

        racingGameController.run();
    }
}
