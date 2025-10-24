package racingcar.domain;

import java.util.List;

public class Cars {

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public void tryToMoveForEach() {
        cars.forEach(Car::tryToMove);
    }

    public Cars frontRunner() {
        int furthestDistance = calculateFurthest();
        List<Car> frontRunner = cars.stream()
                .filter(car -> car.getDistance() == furthestDistance)
                .toList();
        return new Cars(frontRunner);
    }

    private int calculateFurthest() {
        int furthest = 0;
        for (Car car : cars) {
            furthest = Math.max(furthest, car.getDistance());
        }
        return furthest;
    }

    public String names() {
        List<String> names = cars.stream()
                .map(Car::getName)
                .toList();
        return String.join(", ", names);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Car car : cars) {
            sb.append(car.toString()).append("\n");
        }
        return sb.toString();
    }
}
