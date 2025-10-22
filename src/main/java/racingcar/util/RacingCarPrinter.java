package racingcar.util;

import java.util.List;
import racingcar.domain.Car;

public class RacingCarPrinter {
    public static void printExecutionResult(List<Car> cars) {
        for (Car car : cars) {
            StringBuilder sb = new StringBuilder();
            sb.append(car.getName()).append(" : ");

            for (int i = 0; i < car.getPosition(); i++) {
                sb.append("-");
            }

            System.out.println(sb.toString());
        }
        System.out.println();
    }
}
