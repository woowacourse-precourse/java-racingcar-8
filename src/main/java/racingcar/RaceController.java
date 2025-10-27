package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.utility.ConsoleView;
import racingcar.utility.InputParser;

public class RaceController {
    private List<Car> cars = new ArrayList<>();
    private final CarFactory carFactory;

    public RaceController(CarFactory carFactory) {
        this.carFactory = carFactory;
    }

    public void race() {
        String rawNames = ConsoleView.promptCarNames();
        this.cars = carFactory.buildCars(rawNames);

        String rawMoveCount = ConsoleView.promptMoveCount();
        int moveCount = InputParser.parseMoveCount(rawMoveCount);

        ConsoleView.printRaceStatusHeader();
        while (moveCount-- > 0) {
            move();
            showRaceStatus();
        }
        showWinner();

    }

    private void move() {
        for (Car car : cars) {
            int number = Randoms.pickNumberInRange(0, 9);
            if (number >= 4) {
                car.advanceStep();
            }
        }
    }

    private void showRaceStatus() {
        List<String> statusLines = new ArrayList<>();
        for (Car car : cars) {
            String line = car.getName() + " : " + "-".repeat(car.getProgress());
            statusLines.add(line);
        }
        ConsoleView.printRaceStatus(statusLines);
    }

    private void showWinner() {
        List<Car> winners = getWinners();
        List<String> winnerNames = winners.stream()
                .map(Car::getName)
                .collect(Collectors.toList());
        ConsoleView.printWinner(winnerNames);
    }

    private List<Car> getWinners() {
        int maxProgress = cars.stream()
                .mapToInt(Car::getProgress)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getProgress() == maxProgress)
                .collect(Collectors.toList());
    }
}
