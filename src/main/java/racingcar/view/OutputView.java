package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {

    public static void printGameResult(List<Car> cars) {
        for(Car car: cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }
}
