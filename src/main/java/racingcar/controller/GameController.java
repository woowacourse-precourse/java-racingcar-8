package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.RacingGame;
import racingcar.validator.InputValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class GameController {

    private final InputView inputView;
    private final OutputView outputView;

    public GameController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        Cars cars = createCarsFromInput();
        int roundCount = getRoundCountFromInput();

        RacingGame game = new RacingGame(cars);

        playGame(game, roundCount);
        announceWinners(game);
    }

    private Cars createCarsFromInput() {
        List<String> carNames = inputView.readCarNames();
        InputValidator.validateCarNames(carNames);
        return new Cars(carNames);
    }

    private int getRoundCountFromInput() {
        String roundCountInput = inputView.readRoundCount();
        return InputValidator.validateAndParseRoundCount(roundCountInput);
    }

    private void playGame(RacingGame game, int roundCount) {
        outputView.printResultHeader();

        for (int i = 0; i < roundCount; i++) {
            playRound(game);
        }
    }

    private void playRound(RacingGame game) {
        game.playRound();
        outputView.printRoundResult(game.getCars());
    }

    private void announceWinners(RacingGame game) {
        List<Car> winners = game.getCars().findWinners();
        outputView.printWinners(winners);
    }
}