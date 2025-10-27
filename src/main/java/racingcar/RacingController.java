package racingcar;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.MoveStrategy;
import racingcar.domain.RandomMoveStrategy;
import racingcar.view.InputView;
import racingcar.view.ResultView;

import java.util.List;

public class RacingController {

    public void run() {
        Cars cars = readCars(); // 입력
        int tryCount = readTryCount();  // 입력
        ResultView.printStart();

        MoveStrategy strategy = new RandomMoveStrategy();
        runRounds(cars, tryCount, strategy);    // 라운드 진행 및 라운드별 출력
        printWinners(cars);
    }

    private Cars readCars() {
        String carNames = InputView.readCarNames();
        return Cars.fromCommaSeparated(carNames);
    }

    private int readTryCount() {
        return InputView.readTryCount();
    }

    private void runRounds(Cars cars, int tryCount, MoveStrategy strategy) {
        for (int i = 0; i < tryCount; i++) {
            cars.moveAll(strategy);
            ResultView.printRound(cars);
        }
    }

    private void printWinners(Cars cars) {
        List<String> winners = cars.findWinnerNames();
        ResultView.printWinners(winners);
    }
}