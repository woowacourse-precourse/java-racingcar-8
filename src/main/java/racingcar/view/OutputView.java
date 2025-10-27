package racingcar.view;

import racingcar.domain.Cars;

public class OutputView {
    public static void printRaceResult(Cars cars) {
        cars.getCars().forEach(car -> System.out.println(car.toString()));
        System.out.println();
    }
}
