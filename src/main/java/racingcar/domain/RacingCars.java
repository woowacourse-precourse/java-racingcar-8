package racingcar.domain;

import java.util.List;

public class RacingCars {

    private final List<Car> cars;

    public RacingCars(List<Car> cars) {
        this.cars = List.copyOf(cars);
        assertValidState();
    }

    private void assertValidState() {
        assertCarCount();
        assertUniqueNames();
    }

    private void assertCarCount() {
        if (cars.size() < 2) {
            throw new IllegalArgumentException("경주에는 최소 2대 이상의 자동차가 필요합니다.");
        }
    }

    private void assertUniqueNames() {
        long distinctCount = cars.stream()
                .map(Car::getName)
                .distinct()
                .count();

        if (distinctCount != cars.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }

    public void moveAll() {
        cars.forEach(Car::move);
    }

    public List<String> findWinners() {
        Car farthest = findFarthestCar();
        return cars.stream()
                .filter(car -> car.isSamePositionAs(farthest))
                .map(Car::getName)
                .toList();
    }

    private Car findFarthestCar() {
        return cars.stream()
                .reduce(Car::fartherCar)
                .orElseThrow();
    }

    public List<Car> getCars() {
        return List.copyOf(cars);
    }
}
