package racingcar;

import racingcar.domain.Cars;
import racingcar.domain.RandomMoveCondition;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGame {

    public void run() {
        Cars cars = new Cars(InputView.readCarNames());
        int tryCount = InputView.readTryCount();

        OutputView.printResultHeader();
        for (int i = 0; i < tryCount; i++) {
            cars.move(new RandomMoveCondition());
            OutputView.printRoundResult(cars);
        }

        OutputView.printWinners(cars.getWinners());
    }

}
