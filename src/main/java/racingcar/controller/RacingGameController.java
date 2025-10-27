package racingcar.controller;

import java.util.List;
import racingcar.model.Car;
import racingcar.model.RaceHistory;
import racingcar.model.RacingGame;
import racingcar.model.TrialCount;
import racingcar.model.rule.MoveRule;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final MoveRule moveRule;

    public RacingGameController(InputView inputView, OutputView outputView, MoveRule moveRule) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.moveRule = moveRule;
    }

    public void run() {
        List<Car> cars = readNamesAndCreateCars();
        TrialCount trialCount = readTrialCount();

        RacingGame racingGame = new RacingGame(cars, trialCount, moveRule);
        RaceHistory raceHistory = racingGame.start();

        List<Car> winners = racingGame.getWinners();
        outputView.printRacingGameResult(raceHistory, winners);
    }

    private List<Car> readNamesAndCreateCars() {
        List<String> carNames = inputView.readCarNames();

        return carNames.stream()
                .map(Car::new)
                .toList();
    }

    private TrialCount readTrialCount() {
        String trialCountInput = inputView.readTrialCount();
        return new TrialCount(trialCountInput);
    }
}
