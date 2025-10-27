package racingcar;

import java.util.List;

public class RacingGameController {
    private final InputView inputView;

    public RacingGameController(final InputView inputView) {
        this.inputView = inputView;
    }

    public void run() {
        final Cars cars = getCars();
        final Round round = getRounds();
        final MovingRule movingRule = getMovingRule();

        final RacingGame racingGame = RacingGame.of(cars, round, movingRule);
        while (racingGame.playable()) {
            racingGame.play();
        }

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
