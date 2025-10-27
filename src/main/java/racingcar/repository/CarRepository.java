package racingcar.repository;

import java.util.ArrayList;
import java.util.List;
import racingcar.domain.Car;

public class CarRepository {
    private final List<Car> cars = new ArrayList<>();

    public void saveAll(List<Car> carList) {
        cars.addAll(carList);
    }

    public List<Car> findAll() {
        return cars;
    }
}
