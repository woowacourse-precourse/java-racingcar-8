package racingcar.view;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.Car;

public class OutputView {

    public static void printGameResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    public static void printGameWinner(List<Car> winnerCars) {
        List<String> winnerNames = winnerCars.stream()
                .map(Car::getName)
                .collect(Collectors.toList());

        String winners = String.join(",", winnerNames);

        System.out.println("최종 우승자 : " + winners);
    }
}
