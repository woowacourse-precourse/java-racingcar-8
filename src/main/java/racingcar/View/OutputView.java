package racingcar.View;

import racingcar.Model.Car;
import java.util.List;

public class OutputView {

    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getStatus());
        }
        System.out.println();
    }

    public static void printWinners(List<Car> winners) {
        String names = String.join(", ", winners.stream()
                .map(Car::getName)
                .toList());
        System.out.println("최종 우승자 : " + names);
    }
}
