package racingcar.hexagon.domain;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

public class Cars implements Iterable<Car> {
    private final List<Car> cars = new ArrayList<>();

    public Cars() {
    }

    void drive() {
        cars.forEach(Car::drive);
    }

    public void append(Car car) {
        Car copied = car.copy();
        assertNotDuplicated(copied);
        cars.add(copied);
    }

    public Cars getHasMaxDistance() {
        return findMaxDistance()
                .map(this::getCarsEqual)
                .orElseGet(Cars::new);
    }

    public int size() {
        return cars.size();
    }

    public Car get(int index) {
        Car car = cars.get(index);
        return car.copy();
    }

    public Cars copy() {
        Cars copied = new Cars();
        cars.forEach(copied::append);

        return copied;
    }

    private Optional<Distance> findMaxDistance() {
        return cars.stream()
                .max(Car::compareTo)
                .map(Car::getDistance);
    }

    private Cars getCarsEqual(Distance distance) {
        Cars founds = new Cars();
        cars.stream()
                .filter(car -> car.hasEqual(distance))
                .forEach(founds::append);
        return founds;
    }

    private void assertNotDuplicated(Car car) {
        if (cars.contains(car)) {
            throw new IllegalArgumentException("중복된 차량 차량입니다 : " + car.getName());
        }
    }

    @Override
    public Iterator<Car> iterator() {
        return cars.iterator();
    }
}
