package racingcar.controller;

import racingcar.domain.RacingGame;
import racingcar.domain.WinnerDeterminer;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingGameController {

    public void run() {
        List<String> carNames = InputView.readCarNames();
        int tryCount = InputView.readTryCount();

        RacingGame racingGame = new RacingGame(carNames);

        System.out.println("\n실행 결과");

        for (int i = 0; i < tryCount; i++) {
            racingGame.playRound();
            OutputView.printRoundResult(racingGame.getCars());
        }

        System.out.print("최종 우승자 : ");
        WinnerDeterminer winner = racingGame.getWinner();
        OutputView.printWinners(winner.getWinnersNames());
    }
}
