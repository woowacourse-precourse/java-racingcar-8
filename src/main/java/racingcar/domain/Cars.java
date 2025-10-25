package racingcar.domain;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import racingcar.exception.ErrorCode;

public class Cars {

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        validateDuplicateName(cars);
        this.cars = cars;
    }

    private void validateDuplicateName(List<Car> cars) {
        Set<String> nameSet = cars.stream()
                .map(Car::getName)
                .collect(Collectors.toSet());

        if (nameSet.size() != cars.size()) {
            throw new IllegalArgumentException(ErrorCode.INVALID_CAR_NAME.message());
        }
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
