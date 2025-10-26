package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> cars;

    private Cars(List<Car> cars) {
        this.cars = cars;
    }

    public static Cars of(List<Car> cars) {
        return new Cars(cars);
    }

    public void add(Car car) {
        cars.add(car);
    }

    public void moveAll() {
        cars.forEach(Car::move);
    }

    public Distance findMaxDistance() {
        Distance maxDistance = Distance.from(0);
        for(Car car : cars) {
            maxDistance = car.compareAndUpdateMax(maxDistance);
        }
        return maxDistance;
    }

    public Cars findWinners() {
        Distance maxDistance = findMaxDistance();
        return Cars.of(cars.stream()
                .filter(car -> car.isAt(maxDistance))
                .toList());
    }

    public String toStates() {
        return cars.stream()
                .map(Car::toState)
                .collect(Collectors.joining("\n"));
    }

    public String toNames() {
        StringBuilder names = new StringBuilder();
        return cars.stream()
                .map(Car::toName)
                .collect(Collectors.joining(", "));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Cars otherCars = (Cars) o;

        return this.cars.equals(otherCars.cars);
    }

    @Override
    public int hashCode() {
        return cars.hashCode();
    }
}
