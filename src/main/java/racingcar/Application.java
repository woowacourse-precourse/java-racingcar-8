package racingcar;

import racingcar.controller.RacingController;
import racingcar.view.ConsoleInputView;
import racingcar.view.ConsoleOutputView;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import racingcar.view.validator.InputValidator;

public class Application {

    public static void main(String[] args) {
        InputView inputView = new ConsoleInputView(new InputValidator());
        OutputView outputView = new ConsoleOutputView();

        RacingController racingController = new RacingController(inputView, outputView);
        racingController.run();
    }
}
