package racingcar.domain;

import static racingcar.domain.Cars.createByNames;
import static racingcar.io.InputView.closeConsole;
import static racingcar.io.InputView.getAttemptCount;
import static racingcar.io.InputView.getCarNames;
import static racingcar.io.OutputView.showCarStatus;
import static racingcar.io.OutputView.showResultMessage;
import static racingcar.io.OutputView.showWinners;

import java.util.List;

public class RacingGame {
    private static Cars cars;
    private static Integer attemptCount;

    private RacingGame() {
    }

    public static void run() {
        setUpGames();

        showResultMessage();
        driveCars();

        Cars winners = cars.determineWinners();
        showWinners(winners.getCarList());

        closeConsole();
    }

    private static void setUpGames() {
        List<String> carNames = getCarNames();
        cars = createByNames(carNames);
        attemptCount = getAttemptCount();
    }

    private static void driveCars() {
        for (int i = 0; i < attemptCount; i++) {
            cars.driveAll();
            showCarStatus(cars.getCarList());
        }
    }
}
