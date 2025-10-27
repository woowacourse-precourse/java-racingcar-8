package racingcar;

import racingcar.controller.RacingGameController;
import racingcar.service.MoveStrategy;
import racingcar.service.NumberGenerator;
import racingcar.service.RandomMoveStrategy;
import racingcar.service.RandomNumberGenerator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        NumberGenerator numberGenerator = new RandomNumberGenerator();
        MoveStrategy moveStrategy = new RandomMoveStrategy(numberGenerator);

        RacingGameController racingGameController = new RacingGameController(inputView, outputView, moveStrategy);
        racingGameController.run();
    }
}
