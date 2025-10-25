package racingcar;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        RacingGame game = new RacingGame();
        MoveNumberGenerator generator = new RandomMoveNumberGenerator();

        List<String> carNames = inputView.inputCarNames();

        List<Car> cars = game.createCars(carNames, generator);

        int tryCount = inputView.inputTryCount();

        outputView.printRoundHeader();

        for (int i = 0; i < tryCount; i++) {
            game.runOneRound(cars);
            outputView.printRoundResult(cars);
        }

        List<String> winners = game.findWinners(cars);

        outputView.printWinners(winners);

    }
}
