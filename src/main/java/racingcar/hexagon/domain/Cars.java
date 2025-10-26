package racingcar.hexagon.domain;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.StringJoiner;

public class Cars implements Iterable<Car> {
    private final Set<Car> cars = new LinkedHashSet<>();

    public Cars() {
    }

    public Cars drive() {
        Cars newCars = new Cars();

        for (Car car : cars) {
            Car driven = car.drive();
            newCars.add(driven);
        }

        return newCars;
    }

    public void add(Car car) {
        assertUnique(car);
        cars.add(car);
    }

    public Car get(int index) {
        List<Car> cars = List.copyOf(this.cars);
        return cars.get(index);
    }

    public Cars getHasMaxDistance() {
        Optional<Distance> maxDistance = findMax();

        return maxDistance.map(this::getEqual)
                .orElseGet(Cars::new);
    }

    public int size() {
        return cars.size();
    }

    private Optional<Distance> findMax() {
        return cars.stream()
                .max(Car::compareTo)
                .map(Car::distance);
    }

    private Cars getEqual(Distance target) {
        Cars founds = new Cars();

        for (Car car : cars) {
            Distance distance = car.distance();

            if (distance.equals(target)) {
                founds.add(car);
            }
        }

        return founds;
    }

    private void assertUnique(Car car) {
        if (cars.contains(car)) {
            throw new IllegalArgumentException("중복된 차량 차량입니다 : " + car);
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
