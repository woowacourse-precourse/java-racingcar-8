package racingcar;

import racingcar.car.Car;

import java.util.List;
import java.util.stream.Collectors;

public class Merger {
    public static String mergeDot(List<Car> carList) {
       return carList.stream()
               .map(Car::getName)
               .collect(Collectors.joining(","));
    }
}
