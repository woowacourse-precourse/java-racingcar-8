package racingcar.controller;

import racingcar.domain.*;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RacingController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        try {
            String[] carNames = inputView.readCarNames();
            List<Car> carList = Arrays.stream(carNames)
                    .map(String::trim)
                    .map(Car::new)
                    .collect(Collectors.toList());
            Cars cars = new Cars(carList);

            int attemptCount = inputView.readAttemptCount();

            RacingGame racingGame = new RacingGame(cars, attemptCount, new RandomMoveStrategy());
            List<RoundSnapshot> snapshots = racingGame.play();

            outputView.printResultHeader();
            for (RoundSnapshot snapshot : snapshots) {
                outputView.printRound(snapshot);
            }

            List<Car> winners = cars.findWinners();
            outputView.printWinners(winners);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }
}
