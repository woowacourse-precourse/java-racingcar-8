package racingcar.dto;

import java.util.Iterator;
import java.util.List;
import racingcar.model.Car;

public class Cars implements Iterable<Car> {
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = List.copyOf(cars);
    }

    public List<Car> getCars() {
        return cars;
    }

    @Override
    public Iterator<Car> iterator() {
        return cars.iterator();
    }
}
