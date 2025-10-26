package racingcar.Controller;

import racingcar.Model.Car;
import racingcar.Model.MoveStrategy;
import racingcar.Model.RacingGame;
import racingcar.View.InputView;
import racingcar.View.OutputView;

import java.util.List;

public class RacingCarController {

    public void run() {
        List<String> names = InputView.readCarNames();
        int tryCount = InputView.readTryCount();

        List<Car> cars = names.stream()
                .map(String::trim)
                .map(Car::new)
                .toList();

        MoveStrategy moveStrategy = new MoveStrategy();
        RacingGame game = new RacingGame(cars, moveStrategy);

        game.playAllRounds(tryCount);
        OutputView.printWinners(game.findWinners());
    }
}
