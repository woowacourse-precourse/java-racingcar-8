package racingcar.controller;

import racingcar.domain.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingController {

    public void run() {
        List<String> carNames = InputView.readCarNames();
        int rounds = InputView.readRounds();

        RacingGame racingGame = new RacingGame(carNames, rounds);

        playGame(racingGame);
        announceWinners(racingGame);
    }

    private void playGame(RacingGame racingGame) {
        OutputView.printResultHeader();

        for (int round = 0; round < racingGame.getTotalRounds(); round++) {
            racingGame.playRound();
            OutputView.printRoundResult(racingGame.getCars());
        }
    }

    private void announceWinners(RacingGame racingGame) {
        List<String> winners = racingGame.getWinners();
        OutputView.printWinners(winners);
    }
}