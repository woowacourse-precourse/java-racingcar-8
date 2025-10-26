package racingcar.controller;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.Car;
import racingcar.domain.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class GameController {
    private RacingGame racingGame;
    private int trialCount;

    public void start() {
        try {
            List<String> carNames = InputView.readCarNames();
            racingGame = new RacingGame(createCars(carNames));
            trialCount = InputView.readTrialCount();

            OutputView.printStartMessage();

            for (int i = 0; i < trialCount; i++) {
                racingGame.playRound();
                OutputView.printRoundResult(racingGame.getCars());
            }

            OutputView.printWinners(racingGame.getWinners());
        } catch (IllegalArgumentException e) {
            OutputView.printErrorMessage(e.getMessage());
            throw e;
        }
    }

    private List<Car> createCars(List<String> carNames) {
        return carNames.stream()
            .map(Car::new)
            .collect(Collectors.toList());
    }

}
