package racingcar;

import racingcar.presentation.RacingCarController;
import racingcar.presentation.parser.Parser;
import racingcar.presentation.parser.StringDelimiterParser;
import racingcar.presentation.view.ConsoleInputView;
import racingcar.presentation.view.ConsoleOutputView;
import racingcar.presentation.view.InputView;
import racingcar.presentation.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new ConsoleInputView();
        OutputView outputView = new ConsoleOutputView();
        Parser parser = new StringDelimiterParser();

        RacingCarController controller = new RacingCarController(inputView, outputView, parser);
        controller.run();
    }
}
