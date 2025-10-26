package racingcar.io;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.Car;

public class Output {

    public static void print(String message) {
        System.out.println(message);
    }

    public static void printRoundResult(List<Car> cars) {
        String result = cars.stream()
                .map(car -> car.getName() + " : " + car.getProgress())
                .collect(Collectors.joining("\n"));

        System.out.println(result + "\n");
    }
}
