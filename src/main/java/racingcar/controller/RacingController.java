package racingcar.controller;

import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.RacingCars;
import racingcar.domain.RacingGame;
import racingcar.domain.Round;
import racingcar.domain.dto.RoundResult;
import racingcar.domain.strategy.MoveStrategy;
import racingcar.factory.CarFactory;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {

    private final InputView inputView;
    private final OutputView outputView;
    private final MoveStrategy moveStrategy;

    public RacingController(InputView inputView, OutputView outputView, MoveStrategy moveStrategy) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.moveStrategy = moveStrategy;
    }

    public void run() {
        List<String> carNames = inputView.readCarNames();
        List<Car> cars = CarFactory.createCars(carNames, moveStrategy);
        RacingCars racingCars = new RacingCars(cars);

        int tryCount = inputView.readTryCount();
        Round round = new Round(tryCount);

        RacingGame game = new RacingGame(racingCars, round);

        outputView.printStartMessage();

        while (game.hasNextRound()) {
            RoundResult result = game.playNextRound();
            outputView.printRoundResult(result);
        }

        outputView.printWinners(game.findWinners());
    }
}
