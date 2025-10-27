package racingcar;

import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        InputParser inputParser = new InputParser();

        RacingCarGame game = new RacingCarGame(inputView, outputView, inputParser);

        game.run();
    }
}
