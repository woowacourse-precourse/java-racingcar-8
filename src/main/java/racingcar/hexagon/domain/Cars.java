package racingcar.hexagon.domain;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;
import java.util.StringJoiner;

public class Cars implements Iterable<Car> {
    private final Set<Car> cars = new LinkedHashSet<>();

    public Cars() {
    }

    void drive() {
        cars.forEach(Car::drive);
    }

    public void add(Car car) {
        assertUnique(car);
        cars.add(car);
    }

    public Cars getMaxDistance() {
        Optional<Distance> max = findMax();
        return max.map(this::copyHas)
                .orElseGet(Cars::new);
    }

    public int size() {
        return cars.size();
    }

    public Cars copy() {
        Cars copiedCars = new Cars();

        for (Car car : cars) {
            Car copiedCar = car.copy();
            copiedCars.add(copiedCar);
        }

        return copiedCars;
    }

    private Optional<Distance> findMax() {
        return cars.stream()
                .max(Car::compareTo)
                .map(Car::getDistance);
    }

    private Cars copyHas(Distance target) {
        Cars founds = new Cars();

        for (Car car : cars) {
            Distance distance = car.getDistance();

            if (distance.equals(target)) {
                Car copied = car.copy();
                founds.add(copied);
            }
        }

        return founds;
    }

    private void assertUnique(Car car) {
        if (cars.contains(car)) {
            throw new IllegalArgumentException("중복된 차량 차량입니다 : " + car.getName());
        }
    }

    @Override
    public Iterator<Car> iterator() {
        return cars.iterator();
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Cars.class.getSimpleName() + "[", "]")
                .add("cars=" + cars)
                .toString();
    }
}
