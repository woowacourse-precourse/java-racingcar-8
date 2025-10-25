package racingcar.Model;

import java.util.List;
import java.util.ArrayList;

import racingcar.Util.Validator;

public class CreateCar {
    public static List<Car> createCar(List<String> carNames) {
        List<Car> cars = new ArrayList<Car>();
        for(String carName : carNames) {
            Validator.carName(carName);
            cars.add(new Car(carName));
        }
        return cars;
    }
}
