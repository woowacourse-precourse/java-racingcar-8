package racingcar.controller;

import java.util.List;
import racingcar.application.RacingGame;
import racingcar.controller.command.Input;
import racingcar.domain.Cars;
import racingcar.parser.InputParser;
import racingcar.view.InputView;

public class RacingCarController {

    private final InputView inputView;
    private final RacingGame racingGame;

    public RacingCarController(InputView inputView, RacingGame racingGame) {
        this.inputView = inputView;
        this.racingGame = racingGame;
    }

    public void run() {
        Input input = new Input(inputView.getCarNames(), inputView.getTryRound());
        Cars cars = createCars(input.getCarName());
        racingGame.play(cars, input.getTryRound());
    }

    private Cars createCars(String inputCarName) {
        List<String> carNames = InputParser.split(inputCarName);
        return new Cars(carNames);
    }
}
