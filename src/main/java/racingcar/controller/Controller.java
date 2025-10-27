package racingcar.controller;

import racingcar.model.Car;
import racingcar.model.Game;
import racingcar.model.Splitter;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class Controller {
    private static InputView inputView = new InputView();
    private static Splitter splitter = new Splitter();
    private static Game game = new Game();
    private static OutputView outputView = new OutputView();

    public void run() {
        List<String> carNames = splitter.carNames(inputView.inputCarNames());
        List<Car> cars = game.makeCars(carNames);

        int tryCount = inputView.inputTryCount();

        outputView.outputResult();
        for (int i = 0; i < tryCount; i++) {
            game.runOneRound(cars);
            outputView.outputOneRound(cars);
        }

        List<String> winnerNames = game.findWinners(cars);
        outputView.outputWinners(winnerNames);
    }
}
