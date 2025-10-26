package racingcar.domain;

import static racingcar.io.InputView.closeConsole;
import static racingcar.io.InputView.getAttemptCount;
import static racingcar.io.InputView.getCarNames;
import static racingcar.io.OutputView.showCarStatus;
import static racingcar.io.OutputView.showResultMessage;
import static racingcar.io.OutputView.showWinners;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RacingGame {
    private static final List<Car> cars = new ArrayList<>();
    private static Integer attemptCount;

    private RacingGame() {
    }

    public static void run() {
        setUpGames();

        showResultMessage();
        driveCars();

        List<Car> winners = determineWinners();

        showWinners(winners);

        closeConsole();
    }

    private static void setUpGames() {
        List<String> carNames = getCarNames();
        for (String carName : carNames) {
            cars.add(new Car(carName));
        }

        attemptCount = getAttemptCount();
    }

    private static void driveCars() {
        for (int i = 0; i < attemptCount; i++) {
            cars.forEach(Car::drive);
            showCarStatus(cars);
        }
    }

    private static List<Car> determineWinners() {
        Integer maxPosition = getMaxPosition();

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .toList();
    }

    private static Integer getMaxPosition() {
        Optional<Integer> maxPosition = cars.stream()
                .map(Car::getPosition)
                .max(Integer::compareTo);

        return maxPosition.orElseGet(() -> 0);
    }
}
