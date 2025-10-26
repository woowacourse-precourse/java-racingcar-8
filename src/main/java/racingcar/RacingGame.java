package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private List<Car> cars;
    private int attemptCount;

    public void run() {
        setupGame();
    }

    private void setupGame() {
        String carNamesInput = InputReader.readCarNames();
        String attemptCountInput = InputReader.readAttemptCount();

        List<String> carNames = InputParser.parseCarNames(carNamesInput);
        int count = InputParser.parseAttemptCount(attemptCountInput);

        InputValidator.validateCarNames(carNames);
        InputValidator.validateAttemptCount(count);

        this.cars = createCarsFromNames(carNames);
        this.attemptCount = count;
    }

    private List<Car> createCarsFromNames(List<String> names) {
        List<Car> carList = new ArrayList<>();
        for (String name : names) {
            carList.add(new Car(name.trim()));
        }
        return carList;
    }
}
