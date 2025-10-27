package racingcar.model;

import java.util.ArrayList;
import java.util.List;

public class CarFactory {

    public static List<Car> createCars(List<String> carNames) {
        List<Car> carList = new ArrayList<>();
        for (String carName : carNames) {
            carList.add(new Car(carName));
        }
        return carList;
    }
}
