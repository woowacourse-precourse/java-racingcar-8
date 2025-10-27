package racingcar;

import racingcar.controller.RacingController;
import racingcar.view.input.ConsoleInputView;
import racingcar.view.output.ConsoleOutputView;

public class Application {

    public static void main(String[] args) {
        ConsoleInputView consoleInputView = new ConsoleInputView();
        ConsoleOutputView consoleOutputView = new ConsoleOutputView();

        RacingController racingController = new RacingController(consoleInputView, consoleOutputView);

        try {
            racingController.run();
        } finally {
            consoleInputView.closeConsole();
        }
    }
}
