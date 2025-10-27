package racingcar;

import racingcar.controller.InputParser;
import racingcar.controller.RacingCarController;
import racingcar.model.RandomNumberGenerator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        InputParser inputParser = new InputParser();
        RandomNumberGenerator numberGenerator = new RandomNumberGenerator();

        RacingCarController controller = new RacingCarController(inputView, outputView, inputParser, numberGenerator);
        controller.run();
    }
}
