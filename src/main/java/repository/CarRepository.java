package repository;

import domain.Car;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CarRepository {

    private final List<Car> cars = new ArrayList<>();

    public void saveCar(Car car) {
        cars.add(car);
    }

    public List<Car> findAllCars() {
        return Collections.unmodifiableList(cars);
    }


}
