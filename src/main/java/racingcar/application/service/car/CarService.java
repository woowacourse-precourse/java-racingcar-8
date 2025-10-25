package racingcar.application.service.car;

import racingcar.domain.car.Car;
import racingcar.domain.car.NameRule;

import java.util.ArrayList;
import java.util.List;

public class CarService {

    private final NameRule nameRule;

    public CarService(NameRule nameRule) {
        this.nameRule = nameRule;
    }

    public Car create(String name) {
        nameRule.validate(name);

        Car car = Car.of(name);

        return car;
    }

    public List<Car> create(List<String> nameList) {
        List<Car> carList = new ArrayList<>();
        for (String name : nameList) {
            Car car = create(name);

            carList.add(car);
        }

        return carList;
    }
}
