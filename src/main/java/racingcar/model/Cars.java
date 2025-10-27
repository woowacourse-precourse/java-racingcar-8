package racingcar.model;

import racingcar.utils.CarNameValidator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cars {
    private final List<Car> cars;

    public Cars(List<String> carNames) {
        CarNameValidator.validate(carNames);
        this.cars = createCars(carNames);
    }

    private List<Car> createCars(List<String> carNames) {
        List<Car> carList = new ArrayList<>();
        for (String name : carNames) {
            carList.add(new Car(name.trim()));
        }
        return carList;
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    public void moveAll() {
        for (Car car : cars) {
            car.tryMove();
        }
    }

}
