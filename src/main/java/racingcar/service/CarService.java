package racingcar.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import racingcar.model.Car;

public class CarService {

    public List<Car> makeCarList(String carNames) {
        return toCarList(split(carNames));
    }

    private String[] split(String str) {
        return str.split(",");
    }

    private List<Car> toCarList(String[] names) {
        List<Car> cars = new ArrayList<>();
        Arrays.stream(names)
                .forEach(name -> cars.add(new Car(name, 0)));
        return cars;
    }
}
