package racingcar;

import racingcar.controller.RacingController;
import racingcar.domain.CarNameDelimiter;
import racingcar.view.input.ConsoleInputView;
import racingcar.view.output.ConsoleOutputView;

public class Application {

    public static void main(String[] args) {
        ConsoleInputView consoleInputView = new ConsoleInputView();
        ConsoleOutputView consoleOutputView = new ConsoleOutputView();
        CarNameDelimiter carNameDelimiter = new CarNameDelimiter();

        RacingController racingController = new RacingController(consoleInputView, consoleOutputView, carNameDelimiter);

        racingController.run();
    }
}
