package racingcar;

import java.util.List;

public class OutputView {

    public static void printGameResult(List<Car> cars) {
        cars.forEach(car -> {
            System.out.print(car.getName() + " : ");
            System.out.print("-".repeat(car.getDistance()));
            System.out.println();
        });
    }


}
