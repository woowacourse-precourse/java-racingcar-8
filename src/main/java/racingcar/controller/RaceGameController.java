package racingcar.controller;

import java.util.List;
import racingcar.model.Car;
import racingcar.model.CarNameValidator;
import racingcar.model.RaceCountValidator;
import racingcar.model.RaceGame;
import racingcar.service.RaceGameService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RaceGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final RaceGameService raceGameService;

    public RaceGameController(InputView inputView, OutputView outputView, RaceGameService raceGameService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.raceGameService = raceGameService;
    }

    public void run() {
        List<String> carNames = readAndValidateCarNames();
        int roundCount = readAndValidateRoundCount();
        RaceGame raceGame = raceGameService.startGame(carNames, roundCount);
        playGameRounds(raceGame);
        printWinners(raceGame);
    }

    private List<String> readAndValidateCarNames() {
        outputView.printCarNameInputPrompt();
        List<String> carNames = inputView.readCarNames();
        CarNameValidator.validate(carNames);
        return carNames;
    }

    private int readAndValidateRoundCount() {
        outputView.printRoundCountInputPrompt();
        int roundCount = inputView.readRoundCount();
        RaceCountValidator.validate(roundCount);
        return roundCount;
    }

    private void playGameRounds(RaceGame raceGame) {
        outputView.printRaceRoundResultHeader();
        for (int i = 0; i < raceGame.getRoundCount(); i++) {
            List<Car> roundResult = raceGameService.playRound(raceGame);
            outputView.printRaceRoundResult(roundResult);
        }
    }

    private void printWinners(RaceGame raceGame) {
        List<String> winnerNames = raceGameService.findWinners(raceGame);
        outputView.printWinners(winnerNames);
    }
}
