package racingcar.service;

import java.util.ArrayList;
import java.util.List;
import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.util.Separators;
import racingcar.validator.CarValidators;


public class CarService {
    public Cars createCars(String carNames) {
        List<String> names = Separators.deleteEmpty(Separators.spiltToList(carNames));
        CarValidators.checkDuplication(names);
        CarValidators.checkCarCount(names);

        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(createCar(name));
        }
        return new Cars.Builder().cars(cars).build();
    }

    private Car createCar(String name) {
        CarValidators.checkName(name);
        CarValidators.checkOverLength(name);
        return new Car.Builder().name(name).build();
    }
}
