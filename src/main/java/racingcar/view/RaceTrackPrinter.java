package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class RaceTrackPrinter {
    public static void printExecutionResult(List<Car> cars) {
        System.out.println("실행 결과");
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
