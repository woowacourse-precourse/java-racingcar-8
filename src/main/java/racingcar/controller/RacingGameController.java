package racingcar.controller;

import racingcar.domain.RacingGame;
import racingcar.util.RandomNumberGenerator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingGameController {
    private final InputView inputView;
    private final OutputView outputView;
    private final RandomNumberGenerator randomNumberGenerator;

    public RacingGameController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.randomNumberGenerator = new RandomNumberGenerator();
    }

    public void run() {
        List<String> carNames = inputView.readCarNames();
        int roundCount = inputView.readRoundCount();

        RacingGame game = new RacingGame(carNames, roundCount, randomNumberGenerator);

        playGame(game);
        announceWinners(game);
    }

    private void playGame(RacingGame game) {
        outputView.printResultHeader();

        for (int i = 0; i < game.getRoundCount(); i++) {
            game.playRound();
            outputView.printRoundResult(game.getCars());
        }
    }

    private void announceWinners(RacingGame game) {
        List<String> winners = game.getWinners();
        outputView.printWinners(winners);
    }
}