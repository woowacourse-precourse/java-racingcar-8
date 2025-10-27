package racingcar.input;

import java.util.Arrays;
import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.CarName;
import racingcar.domain.Cars;

public final class InputParser {

    private InputParser() {}

    public static Cars parseToCars(String input){
        List<Car> cars = Arrays.stream(input.split(","))
                .map(CarName::of)
                .map(Car::of)
                .toList();

        return Cars.of(cars);
    }
}
