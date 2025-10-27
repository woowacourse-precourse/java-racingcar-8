package racingcar.service;

import java.util.List;
import racingcar.domain.Cars;
import racingcar.domain.move.RandomMoveStrategy;
import racingcar.view.ResultView;

import javax.xml.transform.Result;

public final class RacingGame {
    public void start(String namesLine, int attempts) {
        validateAttempts(attempts);
        Cars cars = Cars.fromCommaSeparated(namesLine);

        ResultView.printHeader();
        for (int i = 0; i < attempts; i++) {
            cars.moveAll(new RandomMoveStrategy());
            ResultView.printRound(cars.list());
        }
        List<String> winners = cars.winnerNames();
        ResultView.printWinners(winners);
    }

    private void validateAttempts(int attempts) {
        if (attempts <= 0) {
            throw new IllegalArgumentException();
        }
    }
}
