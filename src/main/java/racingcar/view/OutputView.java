package racingcar.view;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.model.Car;
import racingcar.util.Constants;

public class OutputView {

    public void printResultText() {
        System.out.println(Constants.RACE_RESULT_MESSAGE.get());
    }

    public void printRoundStatus(List<Car> carList) {
        for (Car car : carList) {
            printCarForward(car);
        }
        printNewline();
    }

    public void printCarForward(Car car) {
        System.out.print(car.getName() + Constants.NAME_RESULT_SEPARATOR.get());
        System.out.println(Constants.MOVEMENT_SIGN.get().repeat(car.getMoveNumber()));
    }

    public void printNewline() {
        System.out.println();
    }

    public void printWinnerNames(List<Car> winners) {
        String winnerNames = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(","));

        System.out.println(Constants.WINNERS_MESSAGE.get()
                + Constants.NAME_RESULT_SEPARATOR.get()
                + winnerNames);
    }
}
