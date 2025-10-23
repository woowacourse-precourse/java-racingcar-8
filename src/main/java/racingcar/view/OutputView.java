package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

public class OutputView {
    private static final String RACING_PROGRESS_MESSAGE = "\n실행 결과";
    private static final String MOVE_SYMBOL = "-";
    private static final String COLON = " : ";

    public static void printRacingResult() {
        System.out.println(RACING_PROGRESS_MESSAGE);
    }

    public static void printRacingProgress(Cars cars) {
        for (Car car : cars.getCars()) {
            System.out.println(car.getCarName() + COLON + MOVE_SYMBOL.repeat(car.getPosition()));
        }
        System.out.println();
    }
}
