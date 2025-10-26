package racingcar.controller;

import racingcar.domain.*;
import racingcar.support.NamesParser;
import racingcar.support.PositiveIntParser;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class GameController {
    public void run() {
        String rawNames = InputView.readNames();
        List<Car> carList = NamesParser.parse(rawNames);

        String rawAttempts = InputView.readAttempts();
        int attempts = PositiveIntParser.parse(rawAttempts);

        Race race = new Race(new Cars(carList));
        MoveStrategy strategy = new RandomMoveStrategy();

        OutputView.printStart();
        for (int i = 0; i < attempts; i++) {
            race.tick(strategy);
            OutputView.printRound(race.currentCars());
        }
        OutputView.printWinners(race.winners());
    }
}
