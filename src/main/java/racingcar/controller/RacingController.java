package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.MoveStrategy;
import racingcar.domain.RandomMoveStrategy;
import racingcar.service.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class RacingController {
    private final InputView input = new InputView();
    private final OutputView output = new OutputView();
    private final RacingService racingService = new RacingService();

    public void run() {
        List<String> names = input.readCarNames();
        int tryCount = input.readTryCount();

        List<Car> cars = racingService.createCars(names);
        output.printResultTitle();

        for (int i = 0; i < tryCount; i++) {
            racingService.raceRound(cars);
            output.printRoundResult(cars);
        }

        List<String> winners = racingService.getWinners(cars);
        output.printWinners(winners);
    }
}
