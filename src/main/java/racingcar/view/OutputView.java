package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

public class OutputView {
    public void printRound(Cars cars) {
        for (Car c : cars.list()) {
            System.out.println((c.name() + " : " + "-".repeat(c.position())));
        }
        System.out.println();
    }
}
