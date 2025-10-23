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

    public Winners findWinners() {
        int maxPosition = findMaxPosition();

        List<String> winners = cars.stream()
                                   .filter(car -> car.getPosition() == maxPosition)
                                   .map(Car::getName)
                                   .toList();

        return new Winners(winners);
    }

    private int findMaxPosition() {
        return cars.stream()
                   .mapToInt(Car::getPosition)
                   .max()
                   .orElse(0);
    }

    @Override
    public Iterator<Car> iterator() {
        return cars.iterator();
    }
}
