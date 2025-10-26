package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private List<Car> cars;
    private int attemptCount;

    public void run() {
        setupGame();
        playRounds();
        showResults();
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

    private void playRounds() {
        OutputPrinter.printRoundResultHeader();
        for (int i = 0; i < this.attemptCount; i++) {
            playRound();
            OutputPrinter.printRoundResult(this.cars);
        }
    }

    private void playRound() {
        for (Car car : this.cars) {
            car.move();
        }
    }

    private List<String> getWinners() {
        int maxPosition = findMaxPosition();
        List<String> winners = new ArrayList<>();
        for (Car car : this.cars) {
            addWinnerIfMaxPosition(car, maxPosition, winners);
        }
        return winners;
    }

    private int findMaxPosition() {
        int maxPosition = 0;
        for (Car car : this.cars) {
            maxPosition = Math.max(maxPosition, car.getPosition());
        }
        return maxPosition;
    }

    private void addWinnerIfMaxPosition(Car car, int maxPosition, List<String> winners) {
        if (car.getPosition() == maxPosition) {
            winners.add(car.getName());
        }
    }

    private void showResults() {
        List<String> winners = getWinners();
        OutputPrinter.printWinners(winners);
    }
}
