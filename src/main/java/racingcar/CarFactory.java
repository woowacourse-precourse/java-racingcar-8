package racingcar;

import java.util.Arrays;
import java.util.List;

public class CarFactory {

    private static List<String> splitInput(String input) {
        return Arrays.stream(input.split(",")).toList();
    }

    private static void validateInput(String input) {
        if (input.isEmpty() || input.isBlank())
            throw new IllegalArgumentException("경주할 자동차를 등록해야합니다.");
    }

    public static List<Car> createCars(String input) {
        validateInput(input);
        List<String> cars = splitInput(input);
        return cars.stream().map(Car::create).toList();
    }

}
