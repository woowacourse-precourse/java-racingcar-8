package racingcar;

import racingcar.controller.RacingGameController;
import racingcar.service.MoveStrategy;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        MoveStrategy moveStrategy = new MoveStrategy();
        RacingGameController racingGameController = new RacingGameController(inputView, outputView, moveStrategy);
        racingGameController.run();
    }
}
