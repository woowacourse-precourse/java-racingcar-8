package racingcar.controller;

import java.util.List;
import racingcar.model.strategy.MovingRule;
import racingcar.model.vo.Name;
import racingcar.model.RacingGame;
import racingcar.model.strategy.RandomMovingRule;
import racingcar.model.vo.Round;
import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingGameController(final InputView inputView,
                                final OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        final Cars cars = getCars();
        final Round round = getRounds();
        final MovingRule movingRule = getMovingRule();

        final RacingGame racingGame = RacingGame.of(cars, round, movingRule);
        outputView.printResultTitle();
        while (racingGame.playable()) {
            racingGame.play();
            outputView.printRoundResult(racingGame.getRoundResult());
        }
        outputView.printWinners(racingGame.getWinners());
    }

    private Cars getCars() {
        final List<Car> carList = inputView.requestCarNames()
                .carNames()
                .stream()
                .map(Name::new)
                .map(Car::of)
                .toList();
        return Cars.of(carList);
    }

    private Round getRounds() {
        final int round = inputView.requestRound().round();
        return Round.of(round);
    }

    private MovingRule getMovingRule() {
        return RandomMovingRule.create();
    }
}
