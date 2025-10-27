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
        List<String> carNames = inputView.readCarNames();
        List<Car> cars = carNames.stream()
                .map(Car::new)
                .toList();

        String trialCountInput = inputView.readTrialCount();
        TrialCount trialCount = new TrialCount(trialCountInput);

        RacingGame racingGame = new RacingGame(cars, trialCount, moveRule);
        RaceHistory raceHistory = racingGame.start();

        List<Car> winners = racingGame.getWinners();

        outputView.printRacingGameResult(raceHistory, winners);
    }
}
