package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.RacingGame;
import racingcar.domain.Winners;
import racingcar.strategy.RandomMoveStrategy;
import racingcar.validator.NameValidator;
import racingcar.validator.TryCountValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.Arrays;
import java.util.List;

public final class GameController {

    public void run() {
        String namesInput = InputView.readNames();
        List<Car> cars = parseCars(namesInput);

        String countInput = InputView.readTryCount();
        int tryCount = TryCountValidator.parseAndValidate(countInput);

        RacingGame game = new RacingGame(cars);
        OutputView.printHeader();

        RandomMoveStrategy random = new RandomMoveStrategy();
        for (int i = 0; i < tryCount; i++) {
            game.playOneRound(random);
            OutputView.printRound(game.cars());
        }

        Winners winners = game.findWinners();
        OutputView.printWinners(winners);
    }

    private List<Car> parseCars(String namesInput) {
        String[] tokens = namesInput.split(",");
        return Arrays.stream(tokens)
                .map(String::trim)
                .peek(NameValidator::validateToken)
                .map(Car::new)
                .toList();
    }

}
