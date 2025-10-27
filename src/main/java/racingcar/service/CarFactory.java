package racingcar.service;

import racingcar.model.Car;
import racingcar.util.ValidatorUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static racingcar.util.ValidatorUtils.*;

public class CarFactory {
    public static List<Car> createCars(String carNames) {
        List<String> namesList = Arrays.stream(carNames.split(",")).toList();
        List<Car> carList = new ArrayList<>();
        for(String name : namesList){
            validateNameLength(name);
            Car car = new Car(name);
            carList.add(car);
        }
        return carList;
    }
}
