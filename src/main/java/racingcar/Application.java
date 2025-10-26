package racingcar;

import racingcar.controller.RacingController;
import racingcar.domain.strategy.MoveStrategy;
import racingcar.domain.strategy.RandomMoveStrategy;
import racingcar.validation.InputValidator;
import racingcar.view.ConsoleInputView;
import racingcar.view.ConsoleOutputView;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {

    public static void main(String[] args) {
        InputView inputView = new ConsoleInputView(new InputValidator());
        OutputView outputView = new ConsoleOutputView();
        MoveStrategy moveStrategy = new RandomMoveStrategy();

        RacingController controller = new RacingController(inputView, outputView, moveStrategy);
        controller.run();
    }
}
