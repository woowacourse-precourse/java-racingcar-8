package racingcar;

import racingcar.domain.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        List<String> carNames = InputView.getCarNames();
        int tryCount = InputView.getTryCount();

        RacingGame racingGame = new RacingGame(carNames);
        OutputView.printResultHeader();

        for (int i = 0; i < tryCount; i++) {
            racingGame.raceOnce();
            OutputView.printRaceResult(racingGame.getCars());
            System.out.println();
        }

        List<String> winners = racingGame.getWinners();
        OutputView.printWinners(winners);
    }
}
