package racingcar.controller;

import java.util.List;
import racingcar.model.Car;
import racingcar.model.CarNameValidator;
import racingcar.model.RaceCountValidator;
import racingcar.model.RaceGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RaceGameController {

    private final InputView inputView;
    private final OutputView outputView;

    public RaceGameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        outputView.printCarNameInputPrompt();
        List<String> carNames = inputView.readCarNames();
        CarNameValidator.validate(carNames);

        outputView.printRoundCountInputPrompt();
        int roundCount = inputView.readRoundCount();
        RaceCountValidator.validate(roundCount);

        RaceGame raceGame = RaceGame.create(carNames, roundCount);
        outputView.printRaceRoundResultHeader();
        for (int i = 0; i < raceGame.getRoundCount(); i++) {
            List<Car> roundResult = raceGame.playRound();
            outputView.printRaceRoundResult(roundResult);
        }

        List<Car> winners = raceGame.findWinners();
        List<String> winnerNames = winners.stream().map(Car::getName).toList();
        outputView.printWinners(winnerNames);
    }
}
