package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;
import java.util.stream.Collectors;

import static racingcar.enums.InfoMessage.EXECUTION_RESULT;
import static racingcar.enums.InfoMessage.FINAL_WINNER;

public class OutputView {
    public OutputView() {
    }

    public void showCurrent(Cars cars) {
        System.out.println(EXECUTION_RESULT.getMessage());
        cars.printCurrent();
        System.out.println();
    }

    public void showWinners(List<Car> winners) {
        System.out.println(FINAL_WINNER.getMessage() + winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", ")));
    }
}
