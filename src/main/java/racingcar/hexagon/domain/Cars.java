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
        assertNotDuplicated(car);
        cars.add(car);
    }

    public List<Car> getHasMaxDistance() {
        return findMaxDistance()
                .map(this::getCarsEqual)
                .orElseGet(List::of);
    }

    public int size() {
        return cars.size();
    }

    public Car get(int index) {
        Car car = cars.get(index);
        return car.copy();
    }

    public Cars copy() {
        Cars copiedCars = new Cars();

        for (Car car : cars) {
            Car copiedCar = car.copy();
            copiedCars.append(copiedCar);
        }

        return copiedCars;
    }

    private Optional<Distance> findMaxDistance() {
        return cars.stream()
                .max(Car::compareTo)
                .map(Car::getDistance);
    }

    private List<Car> getCarsEqual(Distance distance) {
        return cars.stream()
                .filter(car -> car.hasEqual(distance))
                .map(Car::copy)
                .toList();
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
