package racingcar;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {

    public static void printGameResult(List<Car> cars) {
        cars.forEach(car -> {
            System.out.print(car.getName() + " : ");
            System.out.print("-".repeat(car.getDistance()));
            System.out.println();
        });
        System.out.println();
    }

    public static void printWinners(List<Car> winners) {
        String result = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));
        System.out.println("최종 우승자 : " + result);
    }
}
