package racingcar;

import java.util.List;

public class RoundProgress {
    public static void round(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getCarName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }
}
