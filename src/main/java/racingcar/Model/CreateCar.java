package racingcar.Model;

import java.util.List;
import java.util.ArrayList;

public class createCar {
    public static List<Car> createCar(List<String> carNames) {
        List<Car> cars = new ArrayList<Car>();

        for(String carName : carNames) {
            cars.add(new Car(carName));
        }
        return cars;
    }
}
